<template>
  <div class="app">
    <router-view />
    <!-- AI问答悬浮球和弹窗 -->
    <div id="ai-float-ball" @mouseenter="showAIChat = true" @mouseleave="showAIChat = false">
      🤖
    </div>
    <transition name="fade">
      <div v-if="showAIChat" id="ai-chat-window" @mouseenter="showAIChat = true" @mouseleave="showAIChat = false">
        <div class="ai-chat-header">
          <span>AI医疗助手</span>
          <span class="ai-chat-close" @click="showAIChat = false">×</span>
        </div>
        <div class="ai-chat-body" ref="chatBody">
          <div v-for="(msg, idx) in chatList" :key="idx" :style="{marginBottom:'8px'}">
            <b v-if="msg.role==='user'">我：</b>
            <b v-else>AI：</b>
            <span>{{ msg.text }}</span>
          </div>
          <div v-if="loadingAI" style="color:#888;">AI正在思考...</div>
        </div>
        <div class="ai-chat-input">
          <input v-model="inputText" type="text" placeholder="请输入您的问题..." @keydown.enter="sendAIQuestion" />
          <button @click="sendAIQuestion">发送</button>
        </div>
      </div>
    </transition>
  </div>
</template>

<script setup lang="ts">
import { ref, nextTick } from 'vue'
const showAIChat = ref(false)
const inputText = ref('')
const chatList = ref<{role:'user'|'ai',text:string}[]>([])
const loadingAI = ref(false)
const chatBody = ref<HTMLElement|null>(null)

function sendAIQuestion() {
  const question = inputText.value.trim()
  if (!question) return
  chatList.value.push({ role: 'user', text: question })
  inputText.value = ''
  loadingAI.value = true
  nextTick(() => { if(chatBody.value) chatBody.value.scrollTop = chatBody.value.scrollHeight })
  fetch('http://localhost:8082/', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ question })
  })
    .then(res => res.json())
    .then(data => {
      chatList.value.push({ role: 'ai', text: data.answer || data.response || JSON.stringify(data) })
      loadingAI.value = false
      nextTick(() => { if(chatBody.value) chatBody.value.scrollTop = chatBody.value.scrollHeight })
    })
    .catch(() => {
      chatList.value.push({ role: 'ai', text: 'AI服务异常，请稍后再试。' })
      loadingAI.value = false
      nextTick(() => { if(chatBody.value) chatBody.value.scrollTop = chatBody.value.scrollHeight })
    })
}
</script>

<style lang="scss" scoped>
.app {
  width: 100vw;
  height: 100vh;
  background-color: rgba(2, 3, 8, 0.89);
  // overflow: hidden;
}
</style>

<style>
#ai-float-ball {
  position: fixed;
  right: 32px;
  bottom: 32px;
  width: 60px;
  height: 60px;
  background: #4b9cff;
  border-radius: 50%;
  box-shadow: 0 2px 12px #aaa;
  z-index: 99999;
  cursor: pointer;
  display: flex;
  align-items: center;
  justify-content: center;
  color: #fff;
  font-size: 32px;
  transition: box-shadow 0.2s;
}
#ai-float-ball:hover {
  box-shadow: 0 6px 24px #4b9cff;
}
#ai-chat-window {
  position: fixed;
  right: 100px;
  bottom: 100px;
  width: 340px;
  height: 420px;
  background: #fff;
  border-radius: 16px;
  box-shadow: 0 4px 32px #aaa;
  z-index: 100000;
  display: flex;
  flex-direction: column;
  overflow: hidden;
  border: 1.5px solid #4b9cff;
}
.ai-chat-header {
  background: #4b9cff;
  color: #fff;
  padding: 12px 16px;
  font-size: 18px;
  display: flex;
  justify-content: space-between;
  align-items: center;
}
.ai-chat-close {
  cursor: pointer;
  font-size: 22px;
}
.ai-chat-body {
  flex: 1;
  padding: 12px;
  overflow-y: auto;
  background: #f7faff;
  font-size: 15px;
}
.ai-chat-input {
  display: flex;
  border-top: 1px solid #eee;
  padding: 8px;
  background: #fafbfc;
}
.ai-chat-input input {
  flex: 1;
  border: 1px solid #ddd;
  border-radius: 6px;
  padding: 6px 10px;
  font-size: 15px;
  outline: none;
}
.ai-chat-input button {
  margin-left: 8px;
  background: #4b9cff;
  color: #fff;
  border: none;
  border-radius: 6px;
  padding: 6px 16px;
  cursor: pointer;
  font-size: 15px;
}
.fade-enter-active, .fade-leave-active {
  transition: opacity 0.2s;
}
.fade-enter-from, .fade-leave-to {
  opacity: 0;
}
</style>

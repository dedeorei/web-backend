import React from 'react'
import Projects from './pages/Projects'

export default function App() {
  return (
    <div className="min-h-screen p-6">
      <div className="max-w-4xl mx-auto bg-white p-6 rounded-lg shadow">
        <h1 className="text-2xl font-bold mb-4">Project Control</h1>
        <Projects />
      </div>
    </div>
  )
}

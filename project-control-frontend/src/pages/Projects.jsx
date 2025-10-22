import React, { useEffect, useState } from 'react'
import axios from 'axios'
import ProjectList from '../components/ProjectList'
import ProjectForm from '../components/ProjectForm'

const API = 'http://localhost:8080'

export default function Projects() {
  const [projects, setProjects] = useState([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState(null)

  const fetchProjects = async () => {
    try {
      setLoading(true)
      const res = await axios.get(`${API}/projetos`)
      setProjects(res.data)
    } catch (err) {
      setError(err.message)
    } finally {
      setLoading(false)
    }
  }

  useEffect(() => {
    fetchProjects()
  }, [])

  const handleAdd = async (payload) => {
    try {
      await axios.post(`${API}/projetos`, payload)
      fetchProjects()
    } catch (err) {
      alert('Erro ao criar projeto: ' + (err.response?.data?.message || err.message))
    }
  }

  return (
    <div>
      <ProjectForm onAdd={handleAdd} />
      <div className="mt-6">
        <h2 className="text-xl font-semibold mb-3">Projetos cadastrados</h2>
        {loading ? (
          <p>Carregando...</p>
        ) : error ? (
          <p className="text-red-500">Erro: {error}</p>
        ) : (
          <ProjectList projects={projects} />
        )}
      </div>
    </div>
  )
}

import React, { useState } from 'react'

export default function ProjectForm({ onAdd }) {
  const [descricao, setDescricao] = useState('')
  const [dataInicio, setDataInicio] = useState('')
  const [dataFim, setDataFim] = useState('')

  const submit = (e) => {
    e.preventDefault()
    if (!descricao || !dataInicio) {
      alert('Descrição e data de início são obrigatórias')
      return
    }
    onAdd({
      descricao,
      dataInicio,
      dataFim: dataFim || null
    })
    setDescricao('')
    setDataInicio('')
    setDataFim('')
  }

  return (
    <form onSubmit={submit} className="space-y-3">
      <div>
        <label className="block text-sm font-medium mb-1">Descrição</label>
        <input value={descricao} onChange={(e) => setDescricao(e.target.value)} className="w-full px-3 py-2 border rounded" />
      </div>
      <div className="grid grid-cols-2 gap-3">
        <div>
          <label className="block text-sm font-medium mb-1">Data Início</label>
          <input type="date" value={dataInicio} onChange={(e) => setDataInicio(e.target.value)} className="w-full px-3 py-2 border rounded" />
        </div>
        <div>
          <label className="block text-sm font-medium mb-1">Data Fim</label>
          <input type="date" value={dataFim} onChange={(e) => setDataFim(e.target.value)} className="w-full px-3 py-2 border rounded" />
        </div>
      </div>
      <div>
        <button type="submit" className="px-4 py-2 bg-blue-600 text-white rounded">Adicionar Projeto</button>
      </div>
    </form>
  )
}

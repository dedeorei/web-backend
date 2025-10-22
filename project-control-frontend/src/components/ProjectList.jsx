import React from 'react'

export default function ProjectList({ projects }) {
  if (!projects || projects.length === 0) {
    return <p>Nenhum projeto cadastrado.</p>
  }

  return (
    <div className="space-y-4">
      {projects.map((p) => (
        <div key={p.id} className="p-4 bg-gray-50 rounded border">
          <div className="flex justify-between items-center">
            <div>
              <h3 className="font-bold">{p.descricao}</h3>
              <p className="text-sm text-gray-600">
                Início: {p.dataInicio || '—'} | Fim: {p.dataFim || '—'}
              </p>
            </div>
            <div className="text-sm text-gray-700">
              {p.funcionarios && p.funcionarios.length > 0 ? (
                <div>
                  <div className="font-semibold">Funcionários:</div>
                  <ul className="text-sm">
                    {p.funcionarios.map((f, idx) => <li key={idx}>{f}</li>)}
                  </ul>
                </div>
              ) : (
                <span className="italic">Sem funcionários</span>
              )}
            </div>
          </div>
        </div>
      ))}
    </div>
  )
}

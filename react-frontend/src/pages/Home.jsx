import { useEffect, useState } from 'react'

export default function Home() {
  const [stats, setStats] = useState(null)
  const [error, setError] = useState(null)

  useEffect(() => {
    fetch('/api/stats')
      .then(r => r.json())
      .then(setStats)
      .catch(err => setError(err.message))
  }, [])

  return (
    <div>
      <h1>E-Society</h1>
      {error && <p style={{ color: 'red' }}>{error}</p>}
      {stats ? (
        <ul>
          <li>Cities: {stats.city}</li>
          <li>Societies: {stats.society}</li>
          <li>Users: {stats.user}</li>
          <li>Visits: {stats.visit}</li>
        </ul>
      ) : (
        <p>Loading...</p>
      )}
    </div>
  )
}






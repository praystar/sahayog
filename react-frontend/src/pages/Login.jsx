import { useState } from 'react'

export default function Login() {
  const [email, setEmail] = useState('')
  const [password, setPassword] = useState('')
  const onSubmit = (e) => {
    e.preventDefault()
    alert(`Auth placeholder: ${email}`)
  }
  return (
    <form onSubmit={onSubmit} style={{ maxWidth: 360 }}>
      <h2>Login</h2>
      <label>Email</label>
      <input value={email} onChange={e => setEmail(e.target.value)} type="email" required />
      <label>Password</label>
      <input value={password} onChange={e => setPassword(e.target.value)} type="password" required />
      <button type="submit">Login</button>
      <style>{`
        form { display: grid; gap: 8px; }
        input { padding: 8px; }
        button { padding: 8px 12px; }
      `}</style>
    </form>
  )
}






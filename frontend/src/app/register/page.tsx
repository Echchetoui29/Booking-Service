"use client";

import Link from "next/link";
import { FormEvent, useState } from "react";

type AuthResponse = {
  status: "success" | "error";
  message: string;
  username?: string;
  authorizationHeader?: string;
};

export default function RegisterPage() {
  const [username, setUsername] = useState("");
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");
  const [result, setResult] = useState<AuthResponse | null>(null);

  async function onSubmit(event: FormEvent<HTMLFormElement>) {
    event.preventDefault();
    setLoading(true);
    setError("");
    setResult(null);

    try {
      const response = await fetch("/api/auth/register", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ username, email, password }),
      });

      const data = (await response.json()) as AuthResponse;

      if (!response.ok) {
        setError(data.message || "Registration failed");
      } else {
        setResult(data);
      }
    } catch {
      setError("Unable to reach authentication API");
    } finally {
      setLoading(false);
    }
  }

  return (
    <main className="mx-auto w-full max-w-xl px-6 py-10 md:px-10 md:py-14">
      <section className="panel">
        <h1 className="text-3xl font-semibold">Register</h1>
        <p className="mt-2 text-ink/70">Create your account. Credentials are persisted in MongoDB.</p>

        <form onSubmit={onSubmit} className="mt-6 grid gap-4">
          <label className="field-wrap">
            Username
            <input className="field" value={username} onChange={(e) => setUsername(e.target.value)} required />
          </label>
          <label className="field-wrap">
            Email
            <input type="email" className="field" value={email} onChange={(e) => setEmail(e.target.value)} required />
          </label>
          <label className="field-wrap">
            Password
            <input type="password" className="field" value={password} onChange={(e) => setPassword(e.target.value)} minLength={6} required />
          </label>
          <button className="cta" type="submit" disabled={loading}>
            {loading ? "Creating account..." : "Register"}
          </button>
        </form>

        {error ? <p className="mt-4 rounded-md border border-red-400/40 bg-red-50 px-3 py-2 text-sm text-red-700">{error}</p> : null}

        {result?.authorizationHeader ? (
          <div className="mt-4 rounded-md border border-ink/20 bg-white/70 p-3">
            <p className="text-sm font-semibold">Authorization header</p>
            <p className="mt-1 break-all font-mono text-xs">{result.authorizationHeader}</p>
          </div>
        ) : null}

        <p className="mt-4 text-sm text-ink/70">
          Already registered? <Link className="underline" href="/login">Go to login</Link>
        </p>
      </section>
    </main>
  );
}

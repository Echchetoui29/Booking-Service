"use client";

import { FormEvent, useMemo, useState } from "react";

type Mode = "login" | "register";

type AuthResponse = {
  status: "success" | "error";
  message: string;
  username?: string;
  authorizationHeader?: string;
};

export default function AuthModalRings() {
  const [open, setOpen] = useState(false);
  const [mode, setMode] = useState<Mode>("login");
  const [username, setUsername] = useState("");
  const [email, setEmail] = useState("");
  const [password, setPassword] = useState("");
  const [loading, setLoading] = useState(false);
  const [error, setError] = useState("");
  const [result, setResult] = useState<AuthResponse | null>(null);

  const endpoint = mode === "login" ? "/api/auth/login" : "/api/auth/register";

  const canSubmit = useMemo(() => {
    if (!username.trim() || !password.trim()) {
      return false;
    }
    if (mode === "register" && !email.trim()) {
      return false;
    }
    return true;
  }, [email, mode, password, username]);

  function openIn(nextMode: Mode) {
    setMode(nextMode);
    setOpen(true);
    setError("");
    setResult(null);
  }

  async function onSubmit(event: FormEvent<HTMLFormElement>) {
    event.preventDefault();
    if (!canSubmit) {
      return;
    }

    setLoading(true);
    setError("");
    setResult(null);

    const body =
      mode === "login"
        ? { username, password }
        : { username, email, password };

    try {
      const response = await fetch(endpoint, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(body),
      });

      const data = (await response.json()) as AuthResponse;
      if (!response.ok) {
        setError(data.message || "Authentication failed");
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
    <>
      <div className="auth-rings">
        <div className="auth-circle circle-login">
          <h3>Login</h3>
          <p>Already registered?</p>
          <button type="button" className="ring-action" onClick={() => openIn("login")}>
            Sign In
          </button>
        </div>

        <div className="auth-circle circle-register">
          <h3>Register</h3>
          <p>Create your account</p>
          <button type="button" className="ring-action" onClick={() => openIn("register")}>
            Join Now
          </button>
        </div>
      </div>

      {open ? (
        <div className="auth-modal-overlay" role="dialog" aria-modal="true">
          <div className="auth-modal">
            <div className="auth-modal-top">
              <p className="text-sm font-semibold tracking-[0.16em] uppercase text-ink/60">{mode === "login" ? "Sign In" : "Register"}</p>
              <button
                type="button"
                className="auth-close"
                onClick={() => setOpen(false)}
                aria-label="Close"
              >
                ×
              </button>
            </div>

            <form onSubmit={onSubmit} className="mt-3 grid gap-3">
              <label className="field-wrap">
                Username
                <input className="field" value={username} onChange={(e) => setUsername(e.target.value)} required />
              </label>

              {mode === "register" ? (
                <label className="field-wrap">
                  Email
                  <input type="email" className="field" value={email} onChange={(e) => setEmail(e.target.value)} required />
                </label>
              ) : null}

              <label className="field-wrap">
                Password
                <input
                  type="password"
                  className="field"
                  value={password}
                  onChange={(e) => setPassword(e.target.value)}
                  minLength={mode === "register" ? 6 : undefined}
                  required
                />
              </label>

              <button type="submit" className="cta" disabled={!canSubmit || loading}>
                {loading ? "Please wait..." : mode === "login" ? "Login" : "Create account"}
              </button>
            </form>

            <div className="mt-3 flex items-center justify-between text-sm">
              <button
                type="button"
                className="underline"
                onClick={() => {
                  setMode(mode === "login" ? "register" : "login");
                  setError("");
                  setResult(null);
                }}
              >
                {mode === "login" ? "Need an account? Register" : "Already registered? Login"}
              </button>
            </div>

            {error ? <p className="mt-3 rounded-md border border-red-400/40 bg-red-50 px-3 py-2 text-sm text-red-700">{error}</p> : null}

            {result?.authorizationHeader ? (
              <div className="mt-3 rounded-md border border-ink/20 bg-white/75 p-3">
                <p className="text-xs tracking-[0.14em] uppercase text-ink/60">Authorization Header</p>
                <p className="mt-1 break-all font-mono text-xs">{result.authorizationHeader}</p>
              </div>
            ) : null}
          </div>
        </div>
      ) : null}
    </>
  );
}

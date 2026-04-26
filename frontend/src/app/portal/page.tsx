"use client";

import { FormEvent, useMemo, useState } from "react";
import Link from "next/link";

type BookingPayload = {
  customerId: string;
  serviceType: string;
  address: string;
};

type BookingResponse = {
  bookingId: string;
  customerId: string;
  serviceType: string;
  address: string;
  providerId: string | null;
  status: string;
};

const initialPayload: BookingPayload = {
  customerId: "",
  serviceType: "",
  address: "",
};

export default function PortalPage() {
  const [credentials, setCredentials] = useState({ username: "", password: "" });
  const [payload, setPayload] = useState<BookingPayload>(initialPayload);
  const [submitting, setSubmitting] = useState(false);
  const [error, setError] = useState("");
  const [result, setResult] = useState<BookingResponse | null>(null);

  const isFormReady = useMemo(() => {
    return (
      credentials.username.trim().length > 0 &&
      credentials.password.trim().length > 0 &&
      payload.customerId.trim().length > 0 &&
      payload.serviceType.trim().length > 0 &&
      payload.address.trim().length > 0
    );
  }, [credentials.password, credentials.username, payload.address, payload.customerId, payload.serviceType]);

  async function onSubmit(event: FormEvent<HTMLFormElement>) {
    event.preventDefault();
    if (!isFormReady) {
      setError("Please fill all required fields.");
      return;
    }

    setSubmitting(true);
    setError("");
    setResult(null);

    try {
      const response = await fetch("/api/bookings", {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
          Authorization: `Basic ${btoa(`${credentials.username}:${credentials.password}`)}`,
        },
        body: JSON.stringify(payload),
      });

      const data = await response.json();

      if (!response.ok) {
        setError(data?.message ?? "Booking request failed.");
        return;
      }

      setResult(data as BookingResponse);
      setPayload(initialPayload);
    } catch {
      setError("Could not contact API. Verify backend is running on port 8081.");
    } finally {
      setSubmitting(false);
    }
  }

  return (
    <main className="mx-auto w-full max-w-6xl px-6 py-10 md:px-10 md:py-14">
      <section className="mb-6 stagger-up">
        <p className="inline-flex rounded-full border border-ink/15 bg-white/60 px-4 py-1 text-xs font-semibold tracking-[0.2em] uppercase">
          Client Portal
        </p>
        <h1 className="mt-4 text-4xl font-semibold md:text-5xl">Create a booking request</h1>
        <p className="mt-3 text-ink/70">
          Register first in <Link className="underline" href="/register">Register</Link> then authenticate from <Link className="underline" href="/login">Login</Link>.
        </p>
      </section>

      <section className="grid gap-6 md:grid-cols-[1.05fr_0.95fr]">
        <form onSubmit={onSubmit} className="panel flex flex-col gap-5">
          <h2 className="text-lg font-semibold">Authentication</h2>
          <div className="grid gap-4 sm:grid-cols-2">
            <label className="field-wrap">
              Username
              <input
                className="field"
                value={credentials.username}
                onChange={(event) =>
                  setCredentials((previous) => ({ ...previous, username: event.target.value }))
                }
              />
            </label>
            <label className="field-wrap">
              Password
              <input
                type="password"
                className="field"
                value={credentials.password}
                onChange={(event) =>
                  setCredentials((previous) => ({ ...previous, password: event.target.value }))
                }
              />
            </label>
          </div>

          <h2 className="mt-2 text-lg font-semibold">Booking Command</h2>
          <label className="field-wrap">
            Customer ID
            <input
              className="field"
              value={payload.customerId}
              onChange={(event) =>
                setPayload((previous) => ({ ...previous, customerId: event.target.value }))
              }
              placeholder="cust-0042"
            />
          </label>

          <label className="field-wrap">
            Service Type
            <select
              className="field"
              value={payload.serviceType}
              onChange={(event) =>
                setPayload((previous) => ({ ...previous, serviceType: event.target.value }))
              }
            >
              <option value="">Select service</option>
              <option value="PLUMBING">PLUMBING</option>
              <option value="ELECTRICAL">ELECTRICAL</option>
              <option value="CLEANING">CLEANING</option>
              <option value="PAINTING">PAINTING</option>
            </select>
          </label>

          <label className="field-wrap">
            Service Address
            <textarea
              className="field min-h-24 resize-y"
              value={payload.address}
              onChange={(event) =>
                setPayload((previous) => ({ ...previous, address: event.target.value }))
              }
              placeholder="12 Rue de Paris, 75001 Paris"
            />
          </label>

          <button disabled={!isFormReady || submitting} className="cta" type="submit">
            {submitting ? "Sending command..." : "Create Booking"}
          </button>

          {error ? <p className="rounded-md border border-red-400/40 bg-red-50 px-3 py-2 text-sm text-red-700">{error}</p> : null}
        </form>

        <aside className="panel flex flex-col gap-5">
          <h2 className="text-lg font-semibold">Last API Result</h2>
          {!result ? (
            <div className="flex flex-1 items-center justify-center rounded-2xl border border-dashed border-ink/20 bg-white/40 p-6 text-center text-ink/60">
              Submit a booking command to view response details here.
            </div>
          ) : (
            <div className="space-y-4">
              <div className="rounded-2xl border border-ink/10 bg-white/60 p-4">
                <p className="text-xs tracking-[0.15em] uppercase text-ink/50">Booking ID</p>
                <p className="mt-1 break-all font-mono text-sm">{result.bookingId}</p>
              </div>

              <div className="grid gap-3 sm:grid-cols-2">
                <ResultItem label="Customer" value={result.customerId} />
                <ResultItem label="Service" value={result.serviceType} />
                <ResultItem label="Status" value={result.status} />
                <ResultItem label="Provider" value={result.providerId ?? "Pending"} />
              </div>

              <div className="rounded-2xl border border-ink/10 bg-white/60 p-4">
                <p className="text-xs tracking-[0.15em] uppercase text-ink/50">Address</p>
                <p className="mt-1 text-sm leading-relaxed">{result.address}</p>
              </div>
            </div>
          )}
        </aside>
      </section>
    </main>
  );
}

function ResultItem({ label, value }: { label: string; value: string }) {
  return (
    <div className="rounded-2xl border border-ink/10 bg-white/60 p-4">
      <p className="text-xs tracking-[0.15em] uppercase text-ink/50">{label}</p>
      <p className="mt-1 text-sm font-medium">{value}</p>
    </div>
  );
}

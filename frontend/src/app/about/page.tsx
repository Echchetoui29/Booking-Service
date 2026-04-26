export default function AboutPage() {
  return (
    <main className="mx-auto w-full max-w-6xl px-6 py-10 md:px-10 md:py-14">
      <section className="panel stagger-up">
        <p className="inline-flex rounded-full border border-ink/15 bg-white/60 px-4 py-1 text-xs font-semibold tracking-[0.2em] uppercase">
          About Us
        </p>
        <h1 className="mt-4 text-4xl font-semibold md:text-5xl">Built for reliable service at home</h1>
        <p className="mt-4 max-w-3xl text-ink/70">
          Luma was created to make home support simple, trustworthy, and transparent. We connect households with verified providers and keep every step visible from request to completion.
        </p>
      </section>

      <section className="mt-6 grid gap-4 md:grid-cols-3">
        <article className="panel">
          <h2 className="text-xl font-semibold">Mission</h2>
          <p className="mt-2 text-ink/70">Deliver dependable home assistance with clear communication and fast resolution.</p>
        </article>
        <article className="panel">
          <h2 className="text-xl font-semibold">Vision</h2>
          <p className="mt-2 text-ink/70">A client experience where booking and tracking feels as smooth as food delivery.</p>
        </article>
        <article className="panel">
          <h2 className="text-xl font-semibold">Trust</h2>
          <p className="mt-2 text-ink/70">Provider vetting, service feedback, and status events create full transparency.</p>
        </article>
      </section>
    </main>
  );
}

const posts = [
  {
    title: "How to Choose the Right Home Service Provider",
    summary: "Five quick checks to validate reliability before booking your next visit.",
    date: "April 12, 2026",
  },
  {
    title: "Emergency Plumbing: First 10 Minutes Checklist",
    summary: "Reduce damage and prepare useful information before a technician arrives.",
    date: "March 29, 2026",
  },
  {
    title: "Event-Driven Booking: Why Updates Matter",
    summary: "How instant status updates create better trust and less client stress.",
    date: "March 10, 2026",
  },
];

export default function BlogPage() {
  return (
    <main className="mx-auto w-full max-w-6xl px-6 py-10 md:px-10 md:py-14">
      <section className="stagger-up">
        <p className="inline-flex rounded-full border border-ink/15 bg-white/60 px-4 py-1 text-xs font-semibold tracking-[0.2em] uppercase">
          Blog
        </p>
        <h1 className="mt-4 text-4xl font-semibold md:text-5xl">Service tips and product updates</h1>
      </section>

      <section className="mt-6 grid gap-4 md:grid-cols-3">
        {posts.map((post) => (
          <article key={post.title} className="panel">
            <p className="text-xs tracking-[0.14em] uppercase text-ink/55">{post.date}</p>
            <h2 className="mt-2 text-xl font-semibold leading-snug">{post.title}</h2>
            <p className="mt-3 text-sm text-ink/70">{post.summary}</p>
            <button className="pill-link mt-4">Read Article</button>
          </article>
        ))}
      </section>
    </main>
  );
}

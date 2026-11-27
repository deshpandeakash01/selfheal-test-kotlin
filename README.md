# Self-heal test repository: Kotlin (compiler only)

A small shop library (prices in cents: tax, discounts, order lines, free
shipping) with a lint job and a test job, used to test the self-healing CI
agent on Kotlin (compiler only). It is broken on purpose, one case at a time, and the
agent is expected to repair it.

## Set-up (once)

1. Create an empty GitHub repository, e.g. `selfheal-test-kotlin`, and push these files
   to `main` - but NOT `break_it.py` (it is in `.gitignore`; it is the answer key).
2. Move `ci.yml` and `self-heal.yml` into `.github/workflows/`.
3. Add the secrets `SELF_HEAL_TOKEN` and `GOOGLE_API_KEY` (as for selfheal-test).
4. Check that CI is GREEN on `main` before breaking anything.

## Cases

`python break_it.py --list` shows them: easy, medium, hard (see the project's
test_repos/README.md for what each level tests).

## Run the checks locally

    kotlinc -Werror -Wextra -d build/lint src/main/kotlin
    kotlinc -d build/classes src/main/kotlin src/test/kotlin
    java -cp "build/classes:$KOTLIN_HOME/lib/kotlin-stdlib.jar" shop.TestRunnerKt

## Layout

    src/main/kotlin/shop/          the code (Pricing, Shop, Orders)
    src/test/kotlin/shop/          tests and a tiny runner (no framework to download)

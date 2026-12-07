# Security

## Secrets

This repository must not contain secrets. Never commit:

- the release keystore (`*.keystore`, `*.jks`, `*.p12`, `*.pfx`);
- `keystore.properties` or any file with store/key passwords;
- GitHub tokens, API keys or `.env` files;
- base64/exported keystore files.

The release keystore and its password are kept outside the repository. If a
secret is ever committed, revoke or rotate it immediately and remove it from
the Git history before publishing.

A `Secret scan` GitHub Action runs gitleaks on pushes and pull requests.

## Reporting a vulnerability

Please report security issues privately to marciobrasil@gmail.com instead of
opening a public issue.

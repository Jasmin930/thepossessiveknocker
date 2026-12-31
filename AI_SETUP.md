# Ollama setup

Install Ollama from https://ollama.com/download and run `ollama pull qwen2.5:1.5b`.
Keep Ollama running while playing. If needed, start it with `ollama serve`.

In the Minecraft instance's `config/thepossessiveknocker-common.toml`, use

```toml
[ai]
enabled = true
endpoint = "http://127.0.0.1:11434/api/chat"
model = "qwen2.5:1.5b"
```

The logical Minecraft server connects to Ollama. On a dedicated server, run
Ollama on the server machine and configure the endpoint there. Restart the
game or server after changing the configuration. If a request fails, check
`ollama list` and the Minecraft server log for `AI request failed`.

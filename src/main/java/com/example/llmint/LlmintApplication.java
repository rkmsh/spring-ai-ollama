package com.example.llmint;

import jakarta.annotation.PostConstruct;
import org.springframework.ai.document.Document;
import org.springframework.ai.reader.tika.TikaDocumentReader;
import org.springframework.ai.transformer.splitter.TextSplitter;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.io.Resource;

import javax.swing.event.DocumentEvent;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@SpringBootApplication
public class LlmintApplication {

	@Value("classpath:data/spring.pdf")
	private Resource resource;
	private final VectorStore vectorStore;


    public LlmintApplication(VectorStore vectorStore) {
        this.vectorStore = vectorStore;
    }

    public static void main(String[] args) {
		SpringApplication.run(LlmintApplication.class, args);
	}

	@PostConstruct
	void init() throws IOException {
		System.out.println("resource ==>" + resource.getFile().getAbsolutePath().toString());
		TikaDocumentReader reader = new TikaDocumentReader(resource);
		TextSplitter splitter = new TokenTextSplitter();
		List<Document>  documents = splitter.split(reader.read());
		vectorStore.accept(documents);
	}
}
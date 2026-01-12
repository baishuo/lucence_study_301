package org.apache.lucene.demo;

import org.apache.lucene.index.IndexReader;
import org.apache.lucene.store.FSDirectory;

import java.io.File;
import java.io.IOException;

public class BaishuoTestChapter7 {
    public static void main(String[] args) {
        IndexReader reader = null;
        try {
            File indexDir = new File("D:\\lucence_test_file");

            reader = IndexReader.open(FSDirectory.open(indexDir));
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            try {
                reader.close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

    }
}

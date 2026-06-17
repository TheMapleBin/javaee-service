package com.tjb.file.client;

import java.util.List;

/**
 * @author tjb
 * @since 2026-05-14
 */
public interface FileClient {
    void saveFiles(List<Integer> fileIds, String moduleName, String primaryKey);
}

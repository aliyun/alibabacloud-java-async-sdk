// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentloop20260520.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link ListLoopieArtifactsResponseBody} extends {@link TeaModel}
 *
 * <p>ListLoopieArtifactsResponseBody</p>
 */
public class ListLoopieArtifactsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("artifacts")
    private java.util.List<Artifacts> artifacts;

    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private ListLoopieArtifactsResponseBody(Builder builder) {
        this.artifacts = builder.artifacts;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListLoopieArtifactsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return artifacts
     */
    public java.util.List<Artifacts> getArtifacts() {
        return this.artifacts;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<Artifacts> artifacts; 
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListLoopieArtifactsResponseBody model) {
            this.artifacts = model.artifacts;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of files and subdirectories in the current directory.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;path&quot;:&quot;threads/thread-abc123/report.md&quot;,&quot;size&quot;:2048,&quot;lastModified&quot;:&quot;2026-12-01T08:05:00Z&quot;,&quot;isDirectory&quot;:false}]</p>
         */
        public Builder artifacts(java.util.List<Artifacts> artifacts) {
            this.artifacts = artifacts;
            return this;
        }

        /**
         * <p>The maximum number of files and directories to return per page.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token for the next page. If this parameter is not returned or is empty, it indicates that the last page is reached.</p>
         * 
         * <strong>example:</strong>
         * <p>token-example-002</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The unique identifier of the request, which is used for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>7B6B5D4C-3F28-4AE2-9BCF-98B4A7A3C211</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListLoopieArtifactsResponseBody build() {
            return new ListLoopieArtifactsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListLoopieArtifactsResponseBody} extends {@link TeaModel}
     *
     * <p>ListLoopieArtifactsResponseBody</p>
     */
    public static class Artifacts extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("isDirectory")
        private Boolean isDirectory;

        @com.aliyun.core.annotation.NameInMap("lastModified")
        private String lastModified;

        @com.aliyun.core.annotation.NameInMap("path")
        private String path;

        @com.aliyun.core.annotation.NameInMap("size")
        private Long size;

        private Artifacts(Builder builder) {
            this.isDirectory = builder.isDirectory;
            this.lastModified = builder.lastModified;
            this.path = builder.path;
            this.size = builder.size;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Artifacts create() {
            return builder().build();
        }

        /**
         * @return isDirectory
         */
        public Boolean getIsDirectory() {
            return this.isDirectory;
        }

        /**
         * @return lastModified
         */
        public String getLastModified() {
            return this.lastModified;
        }

        /**
         * @return path
         */
        public String getPath() {
            return this.path;
        }

        /**
         * @return size
         */
        public Long getSize() {
            return this.size;
        }

        public static final class Builder {
            private Boolean isDirectory; 
            private String lastModified; 
            private String path; 
            private Long size; 

            private Builder() {
            } 

            private Builder(Artifacts model) {
                this.isDirectory = model.isDirectory;
                this.lastModified = model.lastModified;
                this.path = model.path;
                this.size = model.size;
            } 

            /**
             * <p>Indicates whether the item is a directory. A value of true indicates a directory, and a value of false indicates a file.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder isDirectory(Boolean isDirectory) {
                this.isDirectory = isDirectory;
                return this;
            }

            /**
             * <p>The last modified time of the file. An empty string may be returned for a directory.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-01T08:05:00Z</p>
             */
            public Builder lastModified(String lastModified) {
                this.lastModified = lastModified;
                return this;
            }

            /**
             * <p>The relative path of the file or directory. When downloading a file, pass the file path as the artifactPath parameter.</p>
             * 
             * <strong>example:</strong>
             * <p>threads/thread-abc123/report.md</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            /**
             * <p>The size of the file, in bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>2048</p>
             */
            public Builder size(Long size) {
                this.size = size;
                return this;
            }

            public Artifacts build() {
                return new Artifacts(this);
            } 

        } 

    }
}

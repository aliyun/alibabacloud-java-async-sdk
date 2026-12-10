// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link ListArtifactsResponseBody} extends {@link TeaModel}
 *
 * <p>ListArtifactsResponseBody</p>
 */
public class ListArtifactsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("errorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("errorMsg")
    private String errorMsg;

    @com.aliyun.core.annotation.NameInMap("httpCode")
    private Integer httpCode;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private ListArtifactsResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.errorMsg = builder.errorMsg;
        this.httpCode = builder.httpCode;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListArtifactsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return errorCode
     */
    public String getErrorCode() {
        return this.errorCode;
    }

    /**
     * @return errorMsg
     */
    public String getErrorMsg() {
        return this.errorMsg;
    }

    /**
     * @return httpCode
     */
    public Integer getHttpCode() {
        return this.httpCode;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String errorCode; 
        private String errorMsg; 
        private Integer httpCode; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListArtifactsResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.errorMsg = model.errorMsg;
            this.httpCode = model.httpCode;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The artifact list and pagination information.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error code. This field is not returned if the call is successful. If the call fails, a specific error code is returned to help identify the cause of the error.</p>
         * 
         * <strong>example:</strong>
         * <p>InvalidParameter</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message. This field is not returned if the call is successful. If the call fails, a human-readable error description is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>The specified parameter is invalid.</p>
         */
        public Builder errorMsg(String errorMsg) {
            this.errorMsg = errorMsg;
            return this;
        }

        /**
         * <p>The business status code. This field is not returned if the call is successful. If the call fails, the corresponding HTTP error code is returned, such as 400, 403, 404, or 500.</p>
         * 
         * <strong>example:</strong>
         * <p>400</p>
         */
        public Builder httpCode(Integer httpCode) {
            this.httpCode = httpCode;
            return this;
        }

        /**
         * <p>The request ID, which uniquely identifies the request. You can use this ID for troubleshooting and log correlation.</p>
         * 
         * <strong>example:</strong>
         * <p>A3F5B7C9-1D2E-4F6A-8B9C-0D1E2F3A4B5C</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListArtifactsResponseBody build() {
            return new ListArtifactsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListArtifactsResponseBody} extends {@link TeaModel}
     *
     * <p>ListArtifactsResponseBody</p>
     */
    public static class Artifacts extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("artifactId")
        private String artifactId;

        @com.aliyun.core.annotation.NameInMap("contentType")
        private String contentType;

        @com.aliyun.core.annotation.NameInMap("conversationId")
        private String conversationId;

        @com.aliyun.core.annotation.NameInMap("conversationTitle")
        private String conversationTitle;

        @com.aliyun.core.annotation.NameInMap("createdAt")
        private String createdAt;

        @com.aliyun.core.annotation.NameInMap("metadata")
        private java.util.Map<String, ?> metadata;

        @com.aliyun.core.annotation.NameInMap("path")
        private String path;

        @com.aliyun.core.annotation.NameInMap("title")
        private String title;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("updatedAt")
        private String updatedAt;

        private Artifacts(Builder builder) {
            this.artifactId = builder.artifactId;
            this.contentType = builder.contentType;
            this.conversationId = builder.conversationId;
            this.conversationTitle = builder.conversationTitle;
            this.createdAt = builder.createdAt;
            this.metadata = builder.metadata;
            this.path = builder.path;
            this.title = builder.title;
            this.type = builder.type;
            this.updatedAt = builder.updatedAt;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Artifacts create() {
            return builder().build();
        }

        /**
         * @return artifactId
         */
        public String getArtifactId() {
            return this.artifactId;
        }

        /**
         * @return contentType
         */
        public String getContentType() {
            return this.contentType;
        }

        /**
         * @return conversationId
         */
        public String getConversationId() {
            return this.conversationId;
        }

        /**
         * @return conversationTitle
         */
        public String getConversationTitle() {
            return this.conversationTitle;
        }

        /**
         * @return createdAt
         */
        public String getCreatedAt() {
            return this.createdAt;
        }

        /**
         * @return metadata
         */
        public java.util.Map<String, ?> getMetadata() {
            return this.metadata;
        }

        /**
         * @return path
         */
        public String getPath() {
            return this.path;
        }

        /**
         * @return title
         */
        public String getTitle() {
            return this.title;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return updatedAt
         */
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        public static final class Builder {
            private String artifactId; 
            private String contentType; 
            private String conversationId; 
            private String conversationTitle; 
            private String createdAt; 
            private java.util.Map<String, ?> metadata; 
            private String path; 
            private String title; 
            private String type; 
            private String updatedAt; 

            private Builder() {
            } 

            private Builder(Artifacts model) {
                this.artifactId = model.artifactId;
                this.contentType = model.contentType;
                this.conversationId = model.conversationId;
                this.conversationTitle = model.conversationTitle;
                this.createdAt = model.createdAt;
                this.metadata = model.metadata;
                this.path = model.path;
                this.title = model.title;
                this.type = model.type;
                this.updatedAt = model.updatedAt;
            } 

            /**
             * <p>The artifact ID, which uniquely identifies an analysis artifact.</p>
             * 
             * <strong>example:</strong>
             * <p>01J5ZKQ8M7N2P4R6T8V0W2X4Y6</p>
             */
            public Builder artifactId(String artifactId) {
                this.artifactId = artifactId;
                return this;
            }

            /**
             * <p>The MIME type of the artifact content, such as text/markdown, text/csv, or application/json.</p>
             * 
             * <strong>example:</strong>
             * <p>text/markdown</p>
             */
            public Builder contentType(String contentType) {
                this.contentType = contentType;
                return this;
            }

            /**
             * <p>The ID of the conversation in which the artifact was generated.</p>
             * 
             * <strong>example:</strong>
             * <p>123456789012****#cn-shanghai#1ee04bea-0488-46b6-b85b-827e3cd37e55</p>
             */
            public Builder conversationId(String conversationId) {
                this.conversationId = conversationId;
                return this;
            }

            /**
             * <p>The title of the conversation in which the artifact was generated.</p>
             * 
             * <strong>example:</strong>
             * <p>Sales Trend Analysis for the Last 30 Days</p>
             */
            public Builder conversationTitle(String conversationTitle) {
                this.conversationTitle = conversationTitle;
                return this;
            }

            /**
             * <p>The time when the artifact was created. The time is displayed in UTC and follows the RFC 3339 format, such as 2026-08-27T08:53:38.000Z.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-08-27T08:53:38.000Z</p>
             */
            public Builder createdAt(String createdAt) {
                this.createdAt = createdAt;
                return this;
            }

            /**
             * <p>The metadata of the artifact. The content varies based on the artifact type.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;bytes&quot;:20480,&quot;sha256&quot;:&quot;a1b2c3d4e5f60718293a4b5c6d7e8f90123456789abcdef0123456789abcdef0&quot;,&quot;verified&quot;:true,&quot;runId&quot;:&quot;9f8e7d6c5b4a39281706f5e4d3c2b1a0&quot;,&quot;projectName&quot;:&quot;odps_project&quot;}</p>
             */
            public Builder metadata(java.util.Map<String, ?> metadata) {
                this.metadata = metadata;
                return this;
            }

            /**
             * <p>The relative storage path of the artifact file, which is used to retrieve the artifact content.</p>
             * 
             * <strong>example:</strong>
             * <p>reports/sales-trend-analysis.md</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            /**
             * <p>The title of the artifact.</p>
             * 
             * <strong>example:</strong>
             * <p>Sales Trend Analysis Report for the Last 30 Days</p>
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            /**
             * <p>The artifact type. Valid values: dataset, table, chart, dashboard, report, sql, python, maxframe, and udf.</p>
             * 
             * <strong>example:</strong>
             * <p>report</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The time when the artifact was last updated. The time is displayed in UTC and follows the RFC 3339 format, such as 2026-08-27T08:53:38.000Z.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-08-27T08:53:38.000Z</p>
             */
            public Builder updatedAt(String updatedAt) {
                this.updatedAt = updatedAt;
                return this;
            }

            public Artifacts build() {
                return new Artifacts(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListArtifactsResponseBody} extends {@link TeaModel}
     *
     * <p>ListArtifactsResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("artifacts")
        private java.util.List<Artifacts> artifacts;

        @com.aliyun.core.annotation.NameInMap("maxResults")
        private Integer maxResults;

        @com.aliyun.core.annotation.NameInMap("nextToken")
        private String nextToken;

        @com.aliyun.core.annotation.NameInMap("reportContent")
        private String reportContent;

        @com.aliyun.core.annotation.NameInMap("sharedSystemTask")
        private Boolean sharedSystemTask;

        private Data(Builder builder) {
            this.artifacts = builder.artifacts;
            this.maxResults = builder.maxResults;
            this.nextToken = builder.nextToken;
            this.reportContent = builder.reportContent;
            this.sharedSystemTask = builder.sharedSystemTask;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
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
         * @return reportContent
         */
        public String getReportContent() {
            return this.reportContent;
        }

        /**
         * @return sharedSystemTask
         */
        public Boolean getSharedSystemTask() {
            return this.sharedSystemTask;
        }

        public static final class Builder {
            private java.util.List<Artifacts> artifacts; 
            private Integer maxResults; 
            private String nextToken; 
            private String reportContent; 
            private Boolean sharedSystemTask; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.artifacts = model.artifacts;
                this.maxResults = model.maxResults;
                this.nextToken = model.nextToken;
                this.reportContent = model.reportContent;
                this.sharedSystemTask = model.sharedSystemTask;
            } 

            /**
             * <p>The list of artifacts.</p>
             */
            public Builder artifacts(java.util.List<Artifacts> artifacts) {
                this.artifacts = artifacts;
                return this;
            }

            /**
             * <p>The maximum number of entries to return for the current request.</p>
             * 
             * <strong>example:</strong>
             * <p>50</p>
             */
            public Builder maxResults(Integer maxResults) {
                this.maxResults = maxResults;
                return this;
            }

            /**
             * <p>The pagination token for the next page. An empty string indicates that no more data is available.</p>
             * 
             * <strong>example:</strong>
             * <p>eyJvZmZzZXQiOjUwfQ==</p>
             */
            public Builder nextToken(String nextToken) {
                this.nextToken = nextToken;
                return this;
            }

            /**
             * <p>The UTF-8 body of the corresponding HTML or Markdown file returned when reportPath is specified. The maximum size of a single file is 1 MiB.</p>
             * 
             * <strong>example:</strong>
             * <h1>SQL AI Tuning Optimization Daily Report\n\nCheck SQL jobs that consume a large amount of resources</h1>
             */
            public Builder reportContent(String reportContent) {
                this.reportContent = reportContent;
                return this;
            }

            /**
             * <p>Indicates whether the shared read permissions of the main account system task are used.</p>
             */
            public Builder sharedSystemTask(Boolean sharedSystemTask) {
                this.sharedSystemTask = sharedSystemTask;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}

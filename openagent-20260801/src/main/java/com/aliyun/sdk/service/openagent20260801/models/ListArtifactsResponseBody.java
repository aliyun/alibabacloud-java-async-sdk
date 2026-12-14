// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.openagent20260801.models;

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
    @com.aliyun.core.annotation.Validation(required = true)
    private Data data;

    @com.aliyun.core.annotation.NameInMap("errorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("httpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("success")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean success;

    private ListArtifactsResponseBody(Builder builder) {
        this.data = builder.data;
        this.errorCode = builder.errorCode;
        this.httpStatusCode = builder.httpStatusCode;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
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
     * @return httpStatusCode
     */
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private Data data; 
        private String errorCode; 
        private Integer httpStatusCode; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(ListArtifactsResponseBody model) {
            this.data = model.data;
            this.errorCode = model.errorCode;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The paging list and statistics information of regular session artifacts.</p>
         * <p>This parameter is required.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The business error code. This field is not returned if the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>InvalidParameter</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The HTTP status code. This field is not returned if the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>400</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The error message. This field is not returned if the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>The request parameters are invalid</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID, which is used to locate and troubleshoot issues.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>00000000-0000-4000-8000-000000000001</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful. A value of true indicates success.</p>
         * <p>This parameter is required.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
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
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("fileType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String fileType;

        @com.aliyun.core.annotation.NameInMap("id")
        @com.aliyun.core.annotation.Validation(required = true)
        private String id;

        @com.aliyun.core.annotation.NameInMap("jobExecutionId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String jobExecutionId;

        @com.aliyun.core.annotation.NameInMap("jobScheduleId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String jobScheduleId;

        @com.aliyun.core.annotation.NameInMap("modifiedAt")
        @com.aliyun.core.annotation.Validation(required = true)
        private String modifiedAt;

        @com.aliyun.core.annotation.NameInMap("name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("path")
        @com.aliyun.core.annotation.Validation(required = true)
        private String path;

        @com.aliyun.core.annotation.NameInMap("sessionId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String sessionId;

        @com.aliyun.core.annotation.NameInMap("sourceName")
        @com.aliyun.core.annotation.Validation(required = true)
        private String sourceName;

        @com.aliyun.core.annotation.NameInMap("sourceType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String sourceType;

        private Items(Builder builder) {
            this.fileType = builder.fileType;
            this.id = builder.id;
            this.jobExecutionId = builder.jobExecutionId;
            this.jobScheduleId = builder.jobScheduleId;
            this.modifiedAt = builder.modifiedAt;
            this.name = builder.name;
            this.path = builder.path;
            this.sessionId = builder.sessionId;
            this.sourceName = builder.sourceName;
            this.sourceType = builder.sourceType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return fileType
         */
        public String getFileType() {
            return this.fileType;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return jobExecutionId
         */
        public String getJobExecutionId() {
            return this.jobExecutionId;
        }

        /**
         * @return jobScheduleId
         */
        public String getJobScheduleId() {
            return this.jobScheduleId;
        }

        /**
         * @return modifiedAt
         */
        public String getModifiedAt() {
            return this.modifiedAt;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return path
         */
        public String getPath() {
            return this.path;
        }

        /**
         * @return sessionId
         */
        public String getSessionId() {
            return this.sessionId;
        }

        /**
         * @return sourceName
         */
        public String getSourceName() {
            return this.sourceName;
        }

        /**
         * @return sourceType
         */
        public String getSourceType() {
            return this.sourceType;
        }

        public static final class Builder {
            private String fileType; 
            private String id; 
            private String jobExecutionId; 
            private String jobScheduleId; 
            private String modifiedAt; 
            private String name; 
            private String path; 
            private String sessionId; 
            private String sourceName; 
            private String sourceType; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.fileType = model.fileType;
                this.id = model.id;
                this.jobExecutionId = model.jobExecutionId;
                this.jobScheduleId = model.jobScheduleId;
                this.modifiedAt = model.modifiedAt;
                this.name = model.name;
                this.path = model.path;
                this.sessionId = model.sessionId;
                this.sourceName = model.sourceName;
                this.sourceType = model.sourceType;
            } 

            /**
             * <p>The type of the artifact file. Valid values: image (images), document (documents), spreadsheet (spreadsheets), ppt (presentations), html (web pages), code (code), and other (others).</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>document</p>
             */
            public Builder fileType(String fileType) {
                this.fileType = fileType;
                return this;
            }

            /**
             * <p>The unique identifier of the artifact record, which is a decimal numeric string.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>12345</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The ID of the associated scheduled task execution instance. This value is always null for regular session artifacts.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>ste_0123456789abcdef0123456789abcdef</p>
             */
            public Builder jobExecutionId(String jobExecutionId) {
                this.jobExecutionId = jobExecutionId;
                return this;
            }

            /**
             * <p>The ID of the associated scheduled task. This value is always null for regular session artifacts.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>st_0123456789abcdef0123456789abcdef</p>
             */
            public Builder jobScheduleId(String jobScheduleId) {
                this.jobScheduleId = jobScheduleId;
                return this;
            }

            /**
             * <p>The last modification time of the artifact file, in ISO 8601 format with millisecond precision (UTC).</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-01-01T02:10:00.000Z</p>
             */
            public Builder modifiedAt(String modifiedAt) {
                this.modifiedAt = modifiedAt;
                return this;
            }

            /**
             * <p>The actual file name of the artifact.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>report.pdf</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The relative path of the artifact file in the workspace. The original case is preserved.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>outputs/report.pdf</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            /**
             * <p>The ID of the session to which the artifact belongs. You can use this ID together with path to call GetWorkspaceFileUrl and obtain a temporary download URL.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>session_example_001</p>
             */
            public Builder sessionId(String sessionId) {
                this.sessionId = sessionId;
                return this;
            }

            /**
             * <p>The current title of the session to which the artifact belongs. Returns null if the session is unnamed or if the title retrieval times out or is unreachable.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>Monthly resource inspection analysis</p>
             */
            public Builder sourceName(String sourceName) {
                this.sourceName = sourceName;
                return this;
            }

            /**
             * <p>The source type of the artifact. Valid values: CONVERSATION (regular session) and SCHEDULED_TASK (scheduled task). This operation always returns CONVERSATION.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>CONVERSATION</p>
             */
            public Builder sourceType(String sourceType) {
                this.sourceType = sourceType;
                return this;
            }

            public Items build() {
                return new Items(this);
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
        @com.aliyun.core.annotation.NameInMap("items")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<Items> items;

        @com.aliyun.core.annotation.NameInMap("maxResults")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer maxResults;

        @com.aliyun.core.annotation.NameInMap("nextToken")
        @com.aliyun.core.annotation.Validation(required = true)
        private String nextToken;

        @com.aliyun.core.annotation.NameInMap("total")
        @com.aliyun.core.annotation.Validation(required = true)
        private Long total;

        private Data(Builder builder) {
            this.items = builder.items;
            this.maxResults = builder.maxResults;
            this.nextToken = builder.nextToken;
            this.total = builder.total;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return items
         */
        public java.util.List<Items> getItems() {
            return this.items;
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
         * @return total
         */
        public Long getTotal() {
            return this.total;
        }

        public static final class Builder {
            private java.util.List<Items> items; 
            private Integer maxResults; 
            private String nextToken; 
            private Long total; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.items = model.items;
                this.maxResults = model.maxResults;
                this.nextToken = model.nextToken;
                this.total = model.total;
            } 

            /**
             * <p>The list of artifact file records, sorted in descending order by file modification time and record ID.</p>
             * <p>This parameter is required.</p>
             */
            public Builder items(java.util.List<Items> items) {
                this.items = items;
                return this;
            }

            /**
             * <p>The maximum number of records per page that takes effect for this query.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder maxResults(Integer maxResults) {
                this.maxResults = maxResults;
                return this;
            }

            /**
             * <p>The pagination cursor for the next page. Returns null if the last page is reached or the result is empty.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>eyJ2IjoyLCJpZCI6MTIzNDV9</p>
             */
            public Builder nextToken(String nextToken) {
                this.nextToken = nextToken;
                return this;
            }

            /**
             * <p>The total number of artifacts that meet the current filter conditions.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>42</p>
             */
            public Builder total(Long total) {
                this.total = total;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}

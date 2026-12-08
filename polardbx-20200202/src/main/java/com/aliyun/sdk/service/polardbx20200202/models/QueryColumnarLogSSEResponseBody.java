// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.polardbx20200202.models;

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
 * {@link QueryColumnarLogSSEResponseBody} extends {@link TeaModel}
 *
 * <p>QueryColumnarLogSSEResponseBody</p>
 */
public class QueryColumnarLogSSEResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AccessDeniedDetail")
    private AccessDeniedDetail accessDeniedDetail;

    @com.aliyun.core.annotation.NameInMap("AppliedOffset")
    private Long appliedOffset;

    @com.aliyun.core.annotation.NameInMap("AppliedRowLimit")
    private Long appliedRowLimit;

    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("HasMore")
    private Boolean hasMore;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("Partial")
    private Boolean partial;

    @com.aliyun.core.annotation.NameInMap("QueryElapsedTimeMilliseconds")
    private Long queryElapsedTimeMilliseconds;

    @com.aliyun.core.annotation.NameInMap("QueryId")
    private String queryId;

    @com.aliyun.core.annotation.NameInMap("Records")
    private java.util.List<java.util.Map<String, String>> records;

    @com.aliyun.core.annotation.NameInMap("RecordsSizeBytes")
    private Long recordsSizeBytes;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Retryable")
    private Boolean retryable;

    @com.aliyun.core.annotation.NameInMap("ReturnedRowCount")
    private Long returnedRowCount;

    @com.aliyun.core.annotation.NameInMap("Sequence")
    private Long sequence;

    @com.aliyun.core.annotation.NameInMap("Type")
    private String type;

    private QueryColumnarLogSSEResponseBody(Builder builder) {
        this.accessDeniedDetail = builder.accessDeniedDetail;
        this.appliedOffset = builder.appliedOffset;
        this.appliedRowLimit = builder.appliedRowLimit;
        this.code = builder.code;
        this.hasMore = builder.hasMore;
        this.message = builder.message;
        this.partial = builder.partial;
        this.queryElapsedTimeMilliseconds = builder.queryElapsedTimeMilliseconds;
        this.queryId = builder.queryId;
        this.records = builder.records;
        this.recordsSizeBytes = builder.recordsSizeBytes;
        this.requestId = builder.requestId;
        this.retryable = builder.retryable;
        this.returnedRowCount = builder.returnedRowCount;
        this.sequence = builder.sequence;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QueryColumnarLogSSEResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return accessDeniedDetail
     */
    public AccessDeniedDetail getAccessDeniedDetail() {
        return this.accessDeniedDetail;
    }

    /**
     * @return appliedOffset
     */
    public Long getAppliedOffset() {
        return this.appliedOffset;
    }

    /**
     * @return appliedRowLimit
     */
    public Long getAppliedRowLimit() {
        return this.appliedRowLimit;
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return hasMore
     */
    public Boolean getHasMore() {
        return this.hasMore;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return partial
     */
    public Boolean getPartial() {
        return this.partial;
    }

    /**
     * @return queryElapsedTimeMilliseconds
     */
    public Long getQueryElapsedTimeMilliseconds() {
        return this.queryElapsedTimeMilliseconds;
    }

    /**
     * @return queryId
     */
    public String getQueryId() {
        return this.queryId;
    }

    /**
     * @return records
     */
    public java.util.List<java.util.Map<String, String>> getRecords() {
        return this.records;
    }

    /**
     * @return recordsSizeBytes
     */
    public Long getRecordsSizeBytes() {
        return this.recordsSizeBytes;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return retryable
     */
    public Boolean getRetryable() {
        return this.retryable;
    }

    /**
     * @return returnedRowCount
     */
    public Long getReturnedRowCount() {
        return this.returnedRowCount;
    }

    /**
     * @return sequence
     */
    public Long getSequence() {
        return this.sequence;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder {
        private AccessDeniedDetail accessDeniedDetail; 
        private Long appliedOffset; 
        private Long appliedRowLimit; 
        private String code; 
        private Boolean hasMore; 
        private String message; 
        private Boolean partial; 
        private Long queryElapsedTimeMilliseconds; 
        private String queryId; 
        private java.util.List<java.util.Map<String, String>> records; 
        private Long recordsSizeBytes; 
        private String requestId; 
        private Boolean retryable; 
        private Long returnedRowCount; 
        private Long sequence; 
        private String type; 

        private Builder() {
        } 

        private Builder(QueryColumnarLogSSEResponseBody model) {
            this.accessDeniedDetail = model.accessDeniedDetail;
            this.appliedOffset = model.appliedOffset;
            this.appliedRowLimit = model.appliedRowLimit;
            this.code = model.code;
            this.hasMore = model.hasMore;
            this.message = model.message;
            this.partial = model.partial;
            this.queryElapsedTimeMilliseconds = model.queryElapsedTimeMilliseconds;
            this.queryId = model.queryId;
            this.records = model.records;
            this.recordsSizeBytes = model.recordsSizeBytes;
            this.requestId = model.requestId;
            this.retryable = model.retryable;
            this.returnedRowCount = model.returnedRowCount;
            this.sequence = model.sequence;
            this.type = model.type;
        } 

        /**
         * <p>The details of the access denied error.</p>
         */
        public Builder accessDeniedDetail(AccessDeniedDetail accessDeniedDetail) {
            this.accessDeniedDetail = accessDeniedDetail;
            return this;
        }

        /**
         * <p>This field is returned only when Type is EOF. The top-level SQL LIMIT offset actually applied by the service. If no offset is specified in the SQL statement, the value is 0.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder appliedOffset(Long appliedOffset) {
            this.appliedOffset = appliedOffset;
            return this;
        }

        /**
         * <p>This field is returned only when Type is EOF. The maximum number of rows to return that is actually applied by the service based on the top-level SQL LIMIT, MaxResultRows, and the current service policy. This value does not include the extra row used to probe HasMore.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        public Builder appliedRowLimit(Long appliedRowLimit) {
            this.appliedRowLimit = appliedRowLimit;
            return this;
        }

        /**
         * <p>The stable error code. This field is returned only when Type is ERROR. The caller must handle errors based on this field instead of relying on the Message text.</p>
         * 
         * <strong>example:</strong>
         * <p>InternalError</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>This field is returned only when Type is EOF. Specifies whether the SQL statement submitted by the caller was truncated by the service or API row limit. If the smaller LIMIT in the SQL statement itself is fully executed, the value is false. This does not mean that there is no more data in the underlying table.</p>
         * 
         * <strong>example:</strong>
         * <p>False</p>
         */
        public Builder hasMore(Boolean hasMore) {
            this.hasMore = hasMore;
            return this;
        }

        /**
         * <p>The error summary. This field is returned only when Type is ERROR.</p>
         * 
         * <strong>example:</strong>
         * <p>Query execution failed</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>Specifies whether at least one RECORD event was sent before the ERROR occurred. A value of true indicates that the results received by the caller are incomplete and must not be used as complete query results.</p>
         */
        public Builder partial(Boolean partial) {
            this.partial = partial;
            return this;
        }

        /**
         * <p>This field is returned only when Type is EOF. The time elapsed from the start of the JDBC statement execution to the reading of the last returned row or probe row, in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>125</p>
         */
        public Builder queryElapsedTimeMilliseconds(Long queryElapsedTimeMilliseconds) {
            this.queryElapsedTimeMilliseconds = queryElapsedTimeMilliseconds;
            return this;
        }

        /**
         * <p>The unique identifier generated by the service for this JDBC query. All events in the same SSE stream use the same QueryId.</p>
         * 
         * <strong>example:</strong>
         * <p>5d3d88ea-3df0-4c2d-a8bb-2ec423b86b56</p>
         */
        public Builder queryId(String queryId) {
            this.queryId = queryId;
            return this;
        }

        /**
         * <p>This field is returned only when Type is RECORD. A batch of query results carried by this event. Each row is a JSON key-value object that maps column names to text values. SQL NULL is strictly encoded as the string null.</p>
         */
        public Builder records(java.util.List<java.util.Map<String, String>> records) {
            this.records = records;
            return this;
        }

        /**
         * <p>This field is returned only when Type is EOF. The sum of the UTF-8 byte sizes of the JSON objects for all returned rows. This value does not include arrays, SSE frames, and fixed response fields.</p>
         * 
         * <strong>example:</strong>
         * <p>8192</p>
         */
        public Builder recordsSizeBytes(Long recordsSizeBytes) {
            this.recordsSizeBytes = recordsSizeBytes;
            return this;
        }

        /**
         * <p>The request ID. The same ID is used for all SSE events of the same request, from access, authentication, and routing to querying, to facilitate end-to-end troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>C457B28E-9CAB-4B77-B5C6-5D71B7870B6E</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Specifies whether the current ERROR is suitable for a retry. A value of true indicates that you can retry the request based on the suggestions returned in the error. A value of false indicates that you must modify the request or let the server troubleshoot the issue first.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder retryable(Boolean retryable) {
            this.retryable = retryable;
            return this;
        }

        /**
         * <p>This field is returned only when Type is EOF. The total number of result rows actually returned in this SSE stream.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder returnedRowCount(Long returnedRowCount) {
            this.returnedRowCount = returnedRowCount;
            return this;
        }

        /**
         * <p>The sequence number of the RECORD event, which increments from 1. This field indicates the event sequence, not the result row offset.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder sequence(Long sequence) {
            this.sequence = sequence;
            return this;
        }

        /**
         * <p>The Server-Sent Events (SSE) event type. RECORD carries a batch of query results. EOF indicates that the query is completely finished. ERROR indicates that the query ends abnormally.</p>
         * 
         * <strong>example:</strong>
         * <p>RECORD</p>
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        public QueryColumnarLogSSEResponseBody build() {
            return new QueryColumnarLogSSEResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link QueryColumnarLogSSEResponseBody} extends {@link TeaModel}
     *
     * <p>QueryColumnarLogSSEResponseBody</p>
     */
    public static class AccessDeniedDetail extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AuthAction")
        private String authAction;

        @com.aliyun.core.annotation.NameInMap("AuthPrincipalDisplayName")
        private String authPrincipalDisplayName;

        @com.aliyun.core.annotation.NameInMap("AuthPrincipalOwnerId")
        private String authPrincipalOwnerId;

        @com.aliyun.core.annotation.NameInMap("AuthPrincipalType")
        private String authPrincipalType;

        @com.aliyun.core.annotation.NameInMap("EncodedDiagnosticMessage")
        private String encodedDiagnosticMessage;

        @com.aliyun.core.annotation.NameInMap("NoPermissionType")
        private String noPermissionType;

        @com.aliyun.core.annotation.NameInMap("PolicyType")
        private String policyType;

        private AccessDeniedDetail(Builder builder) {
            this.authAction = builder.authAction;
            this.authPrincipalDisplayName = builder.authPrincipalDisplayName;
            this.authPrincipalOwnerId = builder.authPrincipalOwnerId;
            this.authPrincipalType = builder.authPrincipalType;
            this.encodedDiagnosticMessage = builder.encodedDiagnosticMessage;
            this.noPermissionType = builder.noPermissionType;
            this.policyType = builder.policyType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AccessDeniedDetail create() {
            return builder().build();
        }

        /**
         * @return authAction
         */
        public String getAuthAction() {
            return this.authAction;
        }

        /**
         * @return authPrincipalDisplayName
         */
        public String getAuthPrincipalDisplayName() {
            return this.authPrincipalDisplayName;
        }

        /**
         * @return authPrincipalOwnerId
         */
        public String getAuthPrincipalOwnerId() {
            return this.authPrincipalOwnerId;
        }

        /**
         * @return authPrincipalType
         */
        public String getAuthPrincipalType() {
            return this.authPrincipalType;
        }

        /**
         * @return encodedDiagnosticMessage
         */
        public String getEncodedDiagnosticMessage() {
            return this.encodedDiagnosticMessage;
        }

        /**
         * @return noPermissionType
         */
        public String getNoPermissionType() {
            return this.noPermissionType;
        }

        /**
         * @return policyType
         */
        public String getPolicyType() {
            return this.policyType;
        }

        public static final class Builder {
            private String authAction; 
            private String authPrincipalDisplayName; 
            private String authPrincipalOwnerId; 
            private String authPrincipalType; 
            private String encodedDiagnosticMessage; 
            private String noPermissionType; 
            private String policyType; 

            private Builder() {
            } 

            private Builder(AccessDeniedDetail model) {
                this.authAction = model.authAction;
                this.authPrincipalDisplayName = model.authPrincipalDisplayName;
                this.authPrincipalOwnerId = model.authPrincipalOwnerId;
                this.authPrincipalType = model.authPrincipalType;
                this.encodedDiagnosticMessage = model.encodedDiagnosticMessage;
                this.noPermissionType = model.noPermissionType;
                this.policyType = model.policyType;
            } 

            /**
             * <p>The authenticated action.</p>
             * 
             * <strong>example:</strong>
             * <p>polardbx:QueryColumnarLogSSE</p>
             */
            public Builder authAction(String authAction) {
                this.authAction = authAction;
                return this;
            }

            /**
             * <p>The display name of the authentication principal.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample RAM user</p>
             */
            public Builder authPrincipalDisplayName(String authPrincipalDisplayName) {
                this.authPrincipalDisplayName = authPrincipalDisplayName;
                return this;
            }

            /**
             * <p>The owner ID of the authentication principal.</p>
             * 
             * <strong>example:</strong>
             * <p>111</p>
             */
            public Builder authPrincipalOwnerId(String authPrincipalOwnerId) {
                this.authPrincipalOwnerId = authPrincipalOwnerId;
                return this;
            }

            /**
             * <p>The type of identity used for authentication in the request. Valid values:</p>
             * <ul>
             * <li>SubUser: RAM user.</li>
             * <li>AssumedRoleUser: RAM role.</li>
             * <li>Federated: SSO federated identity.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>222</p>
             */
            public Builder authPrincipalType(String authPrincipalType) {
                this.authPrincipalType = authPrincipalType;
                return this;
            }

            /**
             * <p>The encoded diagnostic message.</p>
             * 
             * <strong>example:</strong>
             * <p>AQEAAAAAaKPfwjY0MzMyODRGLUZCQkQtNTA1RS04MUUxLTc5NTkzODk2MUIzMg==</p>
             */
            public Builder encodedDiagnosticMessage(String encodedDiagnosticMessage) {
                this.encodedDiagnosticMessage = encodedDiagnosticMessage;
                return this;
            }

            /**
             * <p>The type of the denied permission.</p>
             * 
             * <strong>example:</strong>
             * <p>ImplicitDeny</p>
             */
            public Builder noPermissionType(String noPermissionType) {
                this.noPermissionType = noPermissionType;
                return this;
            }

            /**
             * <p>The policy type.</p>
             * 
             * <strong>example:</strong>
             * <p>PRIORITY</p>
             */
            public Builder policyType(String policyType) {
                this.policyType = policyType;
                return this;
            }

            public AccessDeniedDetail build() {
                return new AccessDeniedDetail(this);
            } 

        } 

    }
}

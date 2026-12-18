// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentcore20260804.models;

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
 * {@link DeleteMemoryStoreResponseBody} extends {@link TeaModel}
 *
 * <p>DeleteMemoryStoreResponseBody</p>
 */
public class DeleteMemoryStoreResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("httpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("success")
    private Boolean success;

    private DeleteMemoryStoreResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.httpStatusCode = builder.httpStatusCode;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteMemoryStoreResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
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
        private String code; 
        private Data data; 
        private Integer httpStatusCode; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(DeleteMemoryStoreResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The business status code.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The MemoryStore details.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The HTTP status code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The response message.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>01A00000-0000-0000-0000-000000000001</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public DeleteMemoryStoreResponseBody build() {
            return new DeleteMemoryStoreResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DeleteMemoryStoreResponseBody} extends {@link TeaModel}
     *
     * <p>DeleteMemoryStoreResponseBody</p>
     */
    public static class Encryption extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("coverageVersion")
        private String coverageVersion;

        @com.aliyun.core.annotation.NameInMap("keyStatus")
        private String keyStatus;

        @com.aliyun.core.annotation.NameInMap("maskedKeyId")
        private String maskedKeyId;

        @com.aliyun.core.annotation.NameInMap("mode")
        private String mode;

        @com.aliyun.core.annotation.NameInMap("scope")
        private String scope;

        private Encryption(Builder builder) {
            this.coverageVersion = builder.coverageVersion;
            this.keyStatus = builder.keyStatus;
            this.maskedKeyId = builder.maskedKeyId;
            this.mode = builder.mode;
            this.scope = builder.scope;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Encryption create() {
            return builder().build();
        }

        /**
         * @return coverageVersion
         */
        public String getCoverageVersion() {
            return this.coverageVersion;
        }

        /**
         * @return keyStatus
         */
        public String getKeyStatus() {
            return this.keyStatus;
        }

        /**
         * @return maskedKeyId
         */
        public String getMaskedKeyId() {
            return this.maskedKeyId;
        }

        /**
         * @return mode
         */
        public String getMode() {
            return this.mode;
        }

        /**
         * @return scope
         */
        public String getScope() {
            return this.scope;
        }

        public static final class Builder {
            private String coverageVersion; 
            private String keyStatus; 
            private String maskedKeyId; 
            private String mode; 
            private String scope; 

            private Builder() {
            } 

            private Builder(Encryption model) {
                this.coverageVersion = model.coverageVersion;
                this.keyStatus = model.keyStatus;
                this.maskedKeyId = model.maskedKeyId;
                this.mode = model.mode;
                this.scope = model.scope;
            } 

            /**
             * <p>The version of the verified coverage list.</p>
             * 
             * <strong>example:</strong>
             * <p>memory-common-pool-memories-ots-v1</p>
             */
            public Builder coverageVersion(String coverageVersion) {
                this.coverageVersion = coverageVersion;
                return this;
            }

            /**
             * <p>The authorization and availability status of the customer key. Refer to the details for the real-time status.</p>
             * 
             * <strong>example:</strong>
             * <p>AVAILABLE</p>
             */
            public Builder keyStatus(String keyStatus) {
                this.keyStatus = keyStatus;
                return this;
            }

            /**
             * <p>The masked ID of the customer-managed key.</p>
             * 
             * <strong>example:</strong>
             * <p>****abcdef</p>
             */
            public Builder maskedKeyId(String maskedKeyId) {
                this.maskedKeyId = maskedKeyId;
                return this;
            }

            /**
             * <p>The encryption mode. Valid values:</p>
             * <ul>
             * <li>NONE: Resource-level KMS encryption is disabled.</li>
             * <li>PLATFORM_MANAGED: Platform-managed.</li>
             * <li>CUSTOMER_MANAGED: Customer-managed.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>NONE</p>
             */
            public Builder mode(String mode) {
                this.mode = mode;
                return this;
            }

            /**
             * <p>The verified coverage. This field is omitted in NONE mode. Valid values:</p>
             * <ul>
             * <li>OTS_BASE_TABLES: Independent base tables are verified.</li>
             * <li>UNVERIFIED: Coverage is pending verification.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>OTS_BASE_TABLES</p>
             */
            public Builder scope(String scope) {
                this.scope = scope;
                return this;
            }

            public Encryption build() {
                return new Encryption(this);
            } 

        } 

    }
    /**
     * 
     * {@link DeleteMemoryStoreResponseBody} extends {@link TeaModel}
     *
     * <p>DeleteMemoryStoreResponseBody</p>
     */
    public static class ImportProgress extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        private ImportProgress(Builder builder) {
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ImportProgress create() {
            return builder().build();
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String status; 

            private Builder() {
            } 

            private Builder(ImportProgress model) {
                this.status = model.status;
            } 

            /**
             * <p>The import phase. Valid values:</p>
             * <ul>
             * <li>PENDING: Waiting for initialization.</li>
             * <li>BACKFILLING: Backfilling in progress.</li>
             * <li>FOLLOWING: Historical data has been transferred to incremental consumption.</li>
             * <li>RETRYING: Retrying due to dependency errors.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>FOLLOWING</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public ImportProgress build() {
                return new ImportProgress(this);
            } 

        } 

    }
    /**
     * 
     * {@link DeleteMemoryStoreResponseBody} extends {@link TeaModel}
     *
     * <p>DeleteMemoryStoreResponseBody</p>
     */
    public static class Resource extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("agentIds")
        private java.util.List<String> agentIds;

        @com.aliyun.core.annotation.NameInMap("agentNames")
        private java.util.List<String> agentNames;

        @com.aliyun.core.annotation.NameInMap("agentSpace")
        private String agentSpace;

        @com.aliyun.core.annotation.NameInMap("beginTime")
        private String beginTime;

        @com.aliyun.core.annotation.NameInMap("minStepCount")
        private Integer minStepCount;

        @com.aliyun.core.annotation.NameInMap("serviceNames")
        private java.util.List<String> serviceNames;

        private Resource(Builder builder) {
            this.agentIds = builder.agentIds;
            this.agentNames = builder.agentNames;
            this.agentSpace = builder.agentSpace;
            this.beginTime = builder.beginTime;
            this.minStepCount = builder.minStepCount;
            this.serviceNames = builder.serviceNames;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Resource create() {
            return builder().build();
        }

        /**
         * @return agentIds
         */
        public java.util.List<String> getAgentIds() {
            return this.agentIds;
        }

        /**
         * @return agentNames
         */
        public java.util.List<String> getAgentNames() {
            return this.agentNames;
        }

        /**
         * @return agentSpace
         */
        public String getAgentSpace() {
            return this.agentSpace;
        }

        /**
         * @return beginTime
         */
        public String getBeginTime() {
            return this.beginTime;
        }

        /**
         * @return minStepCount
         */
        public Integer getMinStepCount() {
            return this.minStepCount;
        }

        /**
         * @return serviceNames
         */
        public java.util.List<String> getServiceNames() {
            return this.serviceNames;
        }

        public static final class Builder {
            private java.util.List<String> agentIds; 
            private java.util.List<String> agentNames; 
            private String agentSpace; 
            private String beginTime; 
            private Integer minStepCount; 
            private java.util.List<String> serviceNames; 

            private Builder() {
            } 

            private Builder(Resource model) {
                this.agentIds = model.agentIds;
                this.agentNames = model.agentNames;
                this.agentSpace = model.agentSpace;
                this.beginTime = model.beginTime;
                this.minStepCount = model.minStepCount;
                this.serviceNames = model.serviceNames;
            } 

            /**
             * <p>Specifies an exact match for the primary agent name. If this parameter is omitted or an empty array is passed, all agents are imported.</p>
             */
            public Builder agentIds(java.util.List<String> agentIds) {
                this.agentIds = agentIds;
                return this;
            }

            /**
             * <p>Matches any agent name in the trajectory. If this parameter is omitted or an empty array is passed, all agents are matched.</p>
             */
            public Builder agentNames(java.util.List<String> agentNames) {
                this.agentNames = agentNames;
                return this;
            }

            /**
             * <p>Required when source is specified. Enter the name of the AgentLoop space to which the source belongs. It must be in the same region as the workspace to which the memory store belongs. The backend parses the trajectory storage location.</p>
             * 
             * <strong>example:</strong>
             * <p>support-demo</p>
             */
            public Builder agentSpace(String agentSpace) {
                this.agentSpace = agentSpace;
                return this;
            }

            /**
             * <p>Read by trajectory reception time in ISO 8601 format. If this parameter is omitted, the import starts from the creation time of the memory store.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-02T06:00:00Z</p>
             */
            public Builder beginTime(String beginTime) {
                this.beginTime = beginTime;
                return this;
            }

            /**
             * <p>A non-negative integer. If this parameter is omitted, no limit is applied.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder minStepCount(Integer minStepCount) {
                this.minStepCount = minStepCount;
                return this;
            }

            /**
             * <p>Matches any service name. A single asterisk at the end of the name is supported. If this parameter is omitted or an empty array is passed, all services are matched.</p>
             */
            public Builder serviceNames(java.util.List<String> serviceNames) {
                this.serviceNames = serviceNames;
                return this;
            }

            public Resource build() {
                return new Resource(this);
            } 

        } 

    }
    /**
     * 
     * {@link DeleteMemoryStoreResponseBody} extends {@link TeaModel}
     *
     * <p>DeleteMemoryStoreResponseBody</p>
     */
    public static class Source extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("resource")
        private Resource resource;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private Source(Builder builder) {
            this.resource = builder.resource;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Source create() {
            return builder().build();
        }

        /**
         * @return resource
         */
        public Resource getResource() {
            return this.resource;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private Resource resource; 
            private String type; 

            private Builder() {
            } 

            private Builder(Source model) {
                this.resource = model.resource;
                this.type = model.type;
            } 

            /**
             * <p>Required when source is specified. Select the AgentLoop AgentSpace and trajectory filter conditions.</p>
             */
            public Builder resource(Resource resource) {
                this.resource = resource;
                return this;
            }

            /**
             * <p>Required when source is specified. Valid values: TRAJECTORY (imports AgentLoop trajectories).</p>
             * 
             * <strong>example:</strong>
             * <p>TRAJECTORY</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Source build() {
                return new Source(this);
            } 

        } 

    }
    /**
     * 
     * {@link DeleteMemoryStoreResponseBody} extends {@link TeaModel}
     *
     * <p>DeleteMemoryStoreResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("createdAt")
        private String createdAt;

        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("encryption")
        private Encryption encryption;

        @com.aliyun.core.annotation.NameInMap("eventCount")
        private Long eventCount;

        @com.aliyun.core.annotation.NameInMap("extractInstructions")
        private String extractInstructions;

        @com.aliyun.core.annotation.NameInMap("importProgress")
        private ImportProgress importProgress;

        @com.aliyun.core.annotation.NameInMap("memoryCount")
        private Long memoryCount;

        @com.aliyun.core.annotation.NameInMap("memoryStoreId")
        private String memoryStoreId;

        @com.aliyun.core.annotation.NameInMap("memoryStoreName")
        private String memoryStoreName;

        @com.aliyun.core.annotation.NameInMap("source")
        private Source source;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("updatedAt")
        private String updatedAt;

        @com.aliyun.core.annotation.NameInMap("workspaceId")
        private String workspaceId;

        private Data(Builder builder) {
            this.createdAt = builder.createdAt;
            this.description = builder.description;
            this.encryption = builder.encryption;
            this.eventCount = builder.eventCount;
            this.extractInstructions = builder.extractInstructions;
            this.importProgress = builder.importProgress;
            this.memoryCount = builder.memoryCount;
            this.memoryStoreId = builder.memoryStoreId;
            this.memoryStoreName = builder.memoryStoreName;
            this.source = builder.source;
            this.status = builder.status;
            this.updatedAt = builder.updatedAt;
            this.workspaceId = builder.workspaceId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return createdAt
         */
        public String getCreatedAt() {
            return this.createdAt;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return encryption
         */
        public Encryption getEncryption() {
            return this.encryption;
        }

        /**
         * @return eventCount
         */
        public Long getEventCount() {
            return this.eventCount;
        }

        /**
         * @return extractInstructions
         */
        public String getExtractInstructions() {
            return this.extractInstructions;
        }

        /**
         * @return importProgress
         */
        public ImportProgress getImportProgress() {
            return this.importProgress;
        }

        /**
         * @return memoryCount
         */
        public Long getMemoryCount() {
            return this.memoryCount;
        }

        /**
         * @return memoryStoreId
         */
        public String getMemoryStoreId() {
            return this.memoryStoreId;
        }

        /**
         * @return memoryStoreName
         */
        public String getMemoryStoreName() {
            return this.memoryStoreName;
        }

        /**
         * @return source
         */
        public Source getSource() {
            return this.source;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return updatedAt
         */
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        /**
         * @return workspaceId
         */
        public String getWorkspaceId() {
            return this.workspaceId;
        }

        public static final class Builder {
            private String createdAt; 
            private String description; 
            private Encryption encryption; 
            private Long eventCount; 
            private String extractInstructions; 
            private ImportProgress importProgress; 
            private Long memoryCount; 
            private String memoryStoreId; 
            private String memoryStoreName; 
            private Source source; 
            private String status; 
            private String updatedAt; 
            private String workspaceId; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.createdAt = model.createdAt;
                this.description = model.description;
                this.encryption = model.encryption;
                this.eventCount = model.eventCount;
                this.extractInstructions = model.extractInstructions;
                this.importProgress = model.importProgress;
                this.memoryCount = model.memoryCount;
                this.memoryStoreId = model.memoryStoreId;
                this.memoryStoreName = model.memoryStoreName;
                this.source = model.source;
                this.status = model.status;
                this.updatedAt = model.updatedAt;
                this.workspaceId = model.workspaceId;
            } 

            /**
             * <p>The creation time. The time is in RFC 3339 format. The Z at the end of the example indicates the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-09-23T10:00:00Z</p>
             */
            public Builder createdAt(String createdAt) {
                this.createdAt = createdAt;
                return this;
            }

            /**
             * <p>The MemoryStore description.</p>
             * 
             * <strong>example:</strong>
             * <p>Used to save long-term user preferences</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The encryption mode and verified coverage of the current memory store.</p>
             */
            public Builder encryption(Encryption encryption) {
                this.encryption = encryption;
                return this;
            }

            /**
             * <p>The number of events. You can query this by calling GetMemoryStore.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder eventCount(Long eventCount) {
                this.eventCount = eventCount;
                return this;
            }

            /**
             * <p>The custom extraction instructions.</p>
             * 
             * <strong>example:</strong>
             * <p>Extract only long-term preferences explicitly expressed by the user</p>
             */
            public Builder extractInstructions(String extractInstructions) {
                this.extractInstructions = extractInstructions;
                return this;
            }

            /**
             * <p>The progress of historical backfill and incremental consumption returned when an SLS source is bound.</p>
             */
            public Builder importProgress(ImportProgress importProgress) {
                this.importProgress = importProgress;
                return this;
            }

            /**
             * <p>The number of valid memories. You can query this by calling GetMemoryStore.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder memoryCount(Long memoryCount) {
                this.memoryCount = memoryCount;
                return this;
            }

            /**
             * <p>The MemoryStore ID.</p>
             * 
             * <strong>example:</strong>
             * <p>ms-2f5f9c5a8d0e4c3b</p>
             */
            public Builder memoryStoreId(String memoryStoreId) {
                this.memoryStoreId = memoryStoreId;
                return this;
            }

            /**
             * <p>The MemoryStore name. It cannot be modified after creation.</p>
             * 
             * <strong>example:</strong>
             * <p>customer-memory</p>
             */
            public Builder memoryStoreName(String memoryStoreName) {
                this.memoryStoreName = memoryStoreName;
                return this;
            }

            /**
             * <p>The automatic import source bound during creation. This field is returned only for memory stores configured with external imports.</p>
             */
            public Builder source(Source source) {
                this.source = source;
                return this;
            }

            /**
             * <p>The lifecycle status of the MemoryStore.</p>
             * 
             * <strong>example:</strong>
             * <p>Ready</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The last update time. The time is in RFC 3339 format. The Z at the end of the example indicates the UTC time zone.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-09-23T10:05:00Z</p>
             */
            public Builder updatedAt(String updatedAt) {
                this.updatedAt = updatedAt;
                return this;
            }

            /**
             * <p>The AgentCore workspace ID.</p>
             * 
             * <strong>example:</strong>
             * <p>ws-2f5f9c5a8d0e4c3b</p>
             */
            public Builder workspaceId(String workspaceId) {
                this.workspaceId = workspaceId;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.rdsai20250507.models;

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
 * {@link ListContextDatabaseSyncJobsResponseBody} extends {@link TeaModel}
 *
 * <p>ListContextDatabaseSyncJobsResponseBody</p>
 */
public class ListContextDatabaseSyncJobsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("HttpStatusCode")
    private Long httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private ListContextDatabaseSyncJobsResponseBody(Builder builder) {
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

    public static ListContextDatabaseSyncJobsResponseBody create() {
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
    public Long getHttpStatusCode() {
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
        private Long httpStatusCode; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(ListContextDatabaseSyncJobsResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample value</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The returned data.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The HTTP status code.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder httpStatusCode(Long httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The message.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample value</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>id-001</p>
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

        public ListContextDatabaseSyncJobsResponseBody build() {
            return new ListContextDatabaseSyncJobsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListContextDatabaseSyncJobsResponseBody} extends {@link TeaModel}
     *
     * <p>ListContextDatabaseSyncJobsResponseBody</p>
     */
    public static class Filters extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Exclude")
        private java.util.List<String> exclude;

        @com.aliyun.core.annotation.NameInMap("ExcludedDocumentIds")
        private java.util.List<String> excludedDocumentIds;

        @com.aliyun.core.annotation.NameInMap("Include")
        private java.util.List<String> include;

        @com.aliyun.core.annotation.NameInMap("SizeLimit")
        private Long sizeLimit;

        @com.aliyun.core.annotation.NameInMap("TypeAllowlist")
        private java.util.List<String> typeAllowlist;

        private Filters(Builder builder) {
            this.exclude = builder.exclude;
            this.excludedDocumentIds = builder.excludedDocumentIds;
            this.include = builder.include;
            this.sizeLimit = builder.sizeLimit;
            this.typeAllowlist = builder.typeAllowlist;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Filters create() {
            return builder().build();
        }

        /**
         * @return exclude
         */
        public java.util.List<String> getExclude() {
            return this.exclude;
        }

        /**
         * @return excludedDocumentIds
         */
        public java.util.List<String> getExcludedDocumentIds() {
            return this.excludedDocumentIds;
        }

        /**
         * @return include
         */
        public java.util.List<String> getInclude() {
            return this.include;
        }

        /**
         * @return sizeLimit
         */
        public Long getSizeLimit() {
            return this.sizeLimit;
        }

        /**
         * @return typeAllowlist
         */
        public java.util.List<String> getTypeAllowlist() {
            return this.typeAllowlist;
        }

        public static final class Builder {
            private java.util.List<String> exclude; 
            private java.util.List<String> excludedDocumentIds; 
            private java.util.List<String> include; 
            private Long sizeLimit; 
            private java.util.List<String> typeAllowlist; 

            private Builder() {
            } 

            private Builder(Filters model) {
                this.exclude = model.exclude;
                this.excludedDocumentIds = model.excludedDocumentIds;
                this.include = model.include;
                this.sizeLimit = model.sizeLimit;
                this.typeAllowlist = model.typeAllowlist;
            } 

            /**
             * <p>The list of exclusion rules.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;/Archived documents&quot;]</p>
             */
            public Builder exclude(java.util.List<String> exclude) {
                this.exclude = exclude;
                return this;
            }

            /**
             * <p>The list of excluded document IDs.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;doc-as1llqmkol****&quot;]</p>
             */
            public Builder excludedDocumentIds(java.util.List<String> excludedDocumentIds) {
                this.excludedDocumentIds = excludedDocumentIds;
                return this;
            }

            /**
             * <p>The list of inclusion rules.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;/R&amp;D documents&quot;]</p>
             */
            public Builder include(java.util.List<String> include) {
                this.include = include;
                return this;
            }

            /**
             * <p>The size limit, in bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>2147483648</p>
             */
            public Builder sizeLimit(Long sizeLimit) {
                this.sizeLimit = sizeLimit;
                return this;
            }

            /**
             * <p>The list of allowed document types.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;docx&quot;, &quot;pdf&quot;]</p>
             */
            public Builder typeAllowlist(java.util.List<String> typeAllowlist) {
                this.typeAllowlist = typeAllowlist;
                return this;
            }

            public Filters build() {
                return new Filters(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListContextDatabaseSyncJobsResponseBody} extends {@link TeaModel}
     *
     * <p>ListContextDatabaseSyncJobsResponseBody</p>
     */
    public static class NodeSync extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("SourceDeletion")
        private String sourceDeletion;

        @com.aliyun.core.annotation.NameInMap("StructureConflict")
        private String structureConflict;

        @com.aliyun.core.annotation.NameInMap("StructureMode")
        private String structureMode;

        private NodeSync(Builder builder) {
            this.sourceDeletion = builder.sourceDeletion;
            this.structureConflict = builder.structureConflict;
            this.structureMode = builder.structureMode;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NodeSync create() {
            return builder().build();
        }

        /**
         * @return sourceDeletion
         */
        public String getSourceDeletion() {
            return this.sourceDeletion;
        }

        /**
         * @return structureConflict
         */
        public String getStructureConflict() {
            return this.structureConflict;
        }

        /**
         * @return structureMode
         */
        public String getStructureMode() {
            return this.structureMode;
        }

        public static final class Builder {
            private String sourceDeletion; 
            private String structureConflict; 
            private String structureMode; 

            private Builder() {
            } 

            private Builder(NodeSync model) {
                this.sourceDeletion = model.sourceDeletion;
                this.structureConflict = model.structureConflict;
                this.structureMode = model.structureMode;
            } 

            /**
             * <p>The source deletion policy. Valid values:</p>
             * <ul>
             * <li>keep: Retains the content on the target side after the source node is deleted.</li>
             * <li>delete-confirmed: Synchronously deletes the corresponding content on the target side after confirming that the source is deleted.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>keep</p>
             */
            public Builder sourceDeletion(String sourceDeletion) {
                this.sourceDeletion = sourceDeletion;
                return this;
            }

            /**
             * <p>The structure conflict policy on the target side. Valid values:</p>
             * <ul>
             * <li>preserve-user: Retains the node names or locations modified by users on the target side and does not overwrite them with source values.</li>
             * <li>source-wins: Overwrites target values with source values.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>preserve-user</p>
             */
            public Builder structureConflict(String structureConflict) {
                this.structureConflict = structureConflict;
                return this;
            }

            /**
             * <p>The directory structure mode. Valid values:</p>
             * <ul>
             * <li>flat: Does not retain the source directory hierarchy. Documents are directly written to the target knowledge base.</li>
             * <li>source-tree: Creates a folder hierarchy in the target knowledge base based on the source directory structure.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>source-tree</p>
             */
            public Builder structureMode(String structureMode) {
                this.structureMode = structureMode;
                return this;
            }

            public NodeSync build() {
                return new NodeSync(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListContextDatabaseSyncJobsResponseBody} extends {@link TeaModel}
     *
     * <p>ListContextDatabaseSyncJobsResponseBody</p>
     */
    public static class JobConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("NodeSync")
        private NodeSync nodeSync;

        private JobConfig(Builder builder) {
            this.nodeSync = builder.nodeSync;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static JobConfig create() {
            return builder().build();
        }

        /**
         * @return nodeSync
         */
        public NodeSync getNodeSync() {
            return this.nodeSync;
        }

        public static final class Builder {
            private NodeSync nodeSync; 

            private Builder() {
            } 

            private Builder(JobConfig model) {
                this.nodeSync = model.nodeSync;
            } 

            /**
             * <p>The source directory node synchronization configuration.</p>
             */
            public Builder nodeSync(NodeSync nodeSync) {
                this.nodeSync = nodeSync;
                return this;
            }

            public JobConfig build() {
                return new JobConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListContextDatabaseSyncJobsResponseBody} extends {@link TeaModel}
     *
     * <p>ListContextDatabaseSyncJobsResponseBody</p>
     */
    public static class Jobs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AutoPauseReason")
        private String autoPauseReason;

        @com.aliyun.core.annotation.NameInMap("AutoPaused")
        private Boolean autoPaused;

        @com.aliyun.core.annotation.NameInMap("ConfigVersion")
        private Integer configVersion;

        @com.aliyun.core.annotation.NameInMap("CustomMetadataMapping")
        private String customMetadataMapping;

        @com.aliyun.core.annotation.NameInMap("Enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("Filters")
        private Filters filters;

        @com.aliyun.core.annotation.NameInMap("Id")
        private String id;

        @com.aliyun.core.annotation.NameInMap("JobConfig")
        private JobConfig jobConfig;

        @com.aliyun.core.annotation.NameInMap("KnowledgeBaseId")
        private String knowledgeBaseId;

        @com.aliyun.core.annotation.NameInMap("MetadataMapping")
        private String metadataMapping;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("NextRunAt")
        private String nextRunAt;

        @com.aliyun.core.annotation.NameInMap("ScheduleType")
        private String scheduleType;

        @com.aliyun.core.annotation.NameInMap("SourceId")
        private String sourceId;

        @com.aliyun.core.annotation.NameInMap("TargetId")
        private String targetId;

        private Jobs(Builder builder) {
            this.autoPauseReason = builder.autoPauseReason;
            this.autoPaused = builder.autoPaused;
            this.configVersion = builder.configVersion;
            this.customMetadataMapping = builder.customMetadataMapping;
            this.enabled = builder.enabled;
            this.filters = builder.filters;
            this.id = builder.id;
            this.jobConfig = builder.jobConfig;
            this.knowledgeBaseId = builder.knowledgeBaseId;
            this.metadataMapping = builder.metadataMapping;
            this.name = builder.name;
            this.nextRunAt = builder.nextRunAt;
            this.scheduleType = builder.scheduleType;
            this.sourceId = builder.sourceId;
            this.targetId = builder.targetId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Jobs create() {
            return builder().build();
        }

        /**
         * @return autoPauseReason
         */
        public String getAutoPauseReason() {
            return this.autoPauseReason;
        }

        /**
         * @return autoPaused
         */
        public Boolean getAutoPaused() {
            return this.autoPaused;
        }

        /**
         * @return configVersion
         */
        public Integer getConfigVersion() {
            return this.configVersion;
        }

        /**
         * @return customMetadataMapping
         */
        public String getCustomMetadataMapping() {
            return this.customMetadataMapping;
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return filters
         */
        public Filters getFilters() {
            return this.filters;
        }

        /**
         * @return id
         */
        public String getId() {
            return this.id;
        }

        /**
         * @return jobConfig
         */
        public JobConfig getJobConfig() {
            return this.jobConfig;
        }

        /**
         * @return knowledgeBaseId
         */
        public String getKnowledgeBaseId() {
            return this.knowledgeBaseId;
        }

        /**
         * @return metadataMapping
         */
        public String getMetadataMapping() {
            return this.metadataMapping;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return nextRunAt
         */
        public String getNextRunAt() {
            return this.nextRunAt;
        }

        /**
         * @return scheduleType
         */
        public String getScheduleType() {
            return this.scheduleType;
        }

        /**
         * @return sourceId
         */
        public String getSourceId() {
            return this.sourceId;
        }

        /**
         * @return targetId
         */
        public String getTargetId() {
            return this.targetId;
        }

        public static final class Builder {
            private String autoPauseReason; 
            private Boolean autoPaused; 
            private Integer configVersion; 
            private String customMetadataMapping; 
            private Boolean enabled; 
            private Filters filters; 
            private String id; 
            private JobConfig jobConfig; 
            private String knowledgeBaseId; 
            private String metadataMapping; 
            private String name; 
            private String nextRunAt; 
            private String scheduleType; 
            private String sourceId; 
            private String targetId; 

            private Builder() {
            } 

            private Builder(Jobs model) {
                this.autoPauseReason = model.autoPauseReason;
                this.autoPaused = model.autoPaused;
                this.configVersion = model.configVersion;
                this.customMetadataMapping = model.customMetadataMapping;
                this.enabled = model.enabled;
                this.filters = model.filters;
                this.id = model.id;
                this.jobConfig = model.jobConfig;
                this.knowledgeBaseId = model.knowledgeBaseId;
                this.metadataMapping = model.metadataMapping;
                this.name = model.name;
                this.nextRunAt = model.nextRunAt;
                this.scheduleType = model.scheduleType;
                this.sourceId = model.sourceId;
                this.targetId = model.targetId;
            } 

            /**
             * <p>The reason for the automatic pause.</p>
             * 
             * <strong>example:</strong>
             * <p>3 consecutive run failures</p>
             */
            public Builder autoPauseReason(String autoPauseReason) {
                this.autoPauseReason = autoPauseReason;
                return this;
            }

            /**
             * <p>Indicates whether the job is automatically paused.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder autoPaused(Boolean autoPaused) {
                this.autoPaused = autoPaused;
                return this;
            }

            /**
             * <p>The configuration version number.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder configVersion(Integer configVersion) {
                this.configVersion = configVersion;
                return this;
            }

            /**
             * <p>The custom metadata mapping part of the job. It is a JSON string where keys are metadata field names. This field is not returned if it is not configured.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;Document title&quot;:{&quot;from&quot;:&quot;source.title&quot;}}</p>
             */
            public Builder customMetadataMapping(String customMetadataMapping) {
                this.customMetadataMapping = customMetadataMapping;
                return this;
            }

            /**
             * <p>Indicates whether the job is enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The filter conditions.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;include&quot;:[&quot;/R&amp;D documents/<strong>&quot;],&quot;exclude&quot;:[&quot;/Archived documents/</strong>&quot;],&quot;excludedDocumentIds&quot;:[],&quot;sizeLimit&quot;:2147483648,&quot;typeAllowlist&quot;:[&quot;docx&quot;,&quot;pdf&quot;]}</p>
             */
            public Builder filters(Filters filters) {
                this.filters = filters;
                return this;
            }

            /**
             * <p>The job ID, which is a system-generated UUID.</p>
             * 
             * <strong>example:</strong>
             * <p>550e8400-e29b-41d4-a716-446655440000</p>
             */
            public Builder id(String id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The currently effective configuration of the job. Currently, only nodeSync is included.</p>
             */
            public Builder jobConfig(JobConfig jobConfig) {
                this.jobConfig = jobConfig;
                return this;
            }

            /**
             * <p>The target knowledge base ID.</p>
             * 
             * <strong>example:</strong>
             * <p>kb-as1llqmkol****</p>
             */
            public Builder knowledgeBaseId(String knowledgeBaseId) {
                this.knowledgeBaseId = knowledgeBaseId;
                return this;
            }

            /**
             * <p>The complete metadata mapping that finally takes effect for the job, which is the result of merging the source default mapping and the custom mapping. It is a JSON string where keys are metadata field names.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;Source platform&quot;:&quot;Feishu&quot;,&quot;create_timestamp&quot;:{&quot;from&quot;:&quot;source.sourceCreatedAt&quot;}}</p>
             */
            public Builder metadataMapping(String metadataMapping) {
                this.metadataMapping = metadataMapping;
                return this;
            }

            /**
             * <p>The name.</p>
             * 
             * <strong>example:</strong>
             * <p>R&amp;D team document import</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The next run time.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-09-23T10:00:00+08:00</p>
             */
            public Builder nextRunAt(String nextRunAt) {
                this.nextRunAt = nextRunAt;
                return this;
            }

            /**
             * <p>The schedule type. Valid values: interval and daily-times.</p>
             * 
             * <strong>example:</strong>
             * <p>daily-times</p>
             */
            public Builder scheduleType(String scheduleType) {
                this.scheduleType = scheduleType;
                return this;
            }

            /**
             * <p>The data source ID, which is a system-generated UUID.</p>
             * 
             * <strong>example:</strong>
             * <p>550e8400-e29b-41d4-a716-446655440000</p>
             */
            public Builder sourceId(String sourceId) {
                this.sourceId = sourceId;
                return this;
            }

            /**
             * <p>The target ID, which is a system-generated UUID.</p>
             * 
             * <strong>example:</strong>
             * <p>550e8400-e29b-41d4-a716-446655440000</p>
             */
            public Builder targetId(String targetId) {
                this.targetId = targetId;
                return this;
            }

            public Jobs build() {
                return new Jobs(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListContextDatabaseSyncJobsResponseBody} extends {@link TeaModel}
     *
     * <p>ListContextDatabaseSyncJobsResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Jobs")
        private java.util.List<Jobs> jobs;

        @com.aliyun.core.annotation.NameInMap("Page")
        private Integer page;

        @com.aliyun.core.annotation.NameInMap("PageSize")
        private Integer pageSize;

        @com.aliyun.core.annotation.NameInMap("Total")
        private Integer total;

        private Data(Builder builder) {
            this.jobs = builder.jobs;
            this.page = builder.page;
            this.pageSize = builder.pageSize;
            this.total = builder.total;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return jobs
         */
        public java.util.List<Jobs> getJobs() {
            return this.jobs;
        }

        /**
         * @return page
         */
        public Integer getPage() {
            return this.page;
        }

        /**
         * @return pageSize
         */
        public Integer getPageSize() {
            return this.pageSize;
        }

        /**
         * @return total
         */
        public Integer getTotal() {
            return this.total;
        }

        public static final class Builder {
            private java.util.List<Jobs> jobs; 
            private Integer page; 
            private Integer pageSize; 
            private Integer total; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.jobs = model.jobs;
                this.page = model.page;
                this.pageSize = model.pageSize;
                this.total = model.total;
            } 

            /**
             * <p>The list of import jobs.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;Id&quot;:&quot;job-as1llqmkol****&quot;, &quot;SourceId&quot;:&quot;src-as1llqmkol****&quot;, &quot;TargetId&quot;:&quot;tg-as1llqmkol****&quot;, &quot;KnowledgeBaseId&quot;:&quot;kb-as1llqmkol****&quot;}]</p>
             */
            public Builder jobs(java.util.List<Jobs> jobs) {
                this.jobs = jobs;
                return this;
            }

            /**
             * <p>The page number, starting from 1.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder page(Integer page) {
                this.page = page;
                return this;
            }

            /**
             * <p>The number of entries per page.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder pageSize(Integer pageSize) {
                this.pageSize = pageSize;
                return this;
            }

            /**
             * <p>The total number of entries.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder total(Integer total) {
                this.total = total;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}

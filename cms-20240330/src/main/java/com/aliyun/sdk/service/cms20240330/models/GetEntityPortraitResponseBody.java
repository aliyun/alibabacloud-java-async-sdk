// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link GetEntityPortraitResponseBody} extends {@link TeaModel}
 *
 * <p>GetEntityPortraitResponseBody</p>
 */
public class GetEntityPortraitResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("entityId")
    private String entityId;

    @com.aliyun.core.annotation.NameInMap("entityType")
    private String entityType;

    @com.aliyun.core.annotation.NameInMap("sections")
    private java.util.List<Sections> sections;

    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    private GetEntityPortraitResponseBody(Builder builder) {
        this.entityId = builder.entityId;
        this.entityType = builder.entityType;
        this.sections = builder.sections;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetEntityPortraitResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return entityId
     */
    public String getEntityId() {
        return this.entityId;
    }

    /**
     * @return entityType
     */
    public String getEntityType() {
        return this.entityType;
    }

    /**
     * @return sections
     */
    public java.util.List<Sections> getSections() {
        return this.sections;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder {
        private String entityId; 
        private String entityType; 
        private java.util.List<Sections> sections; 
        private String workspace; 

        private Builder() {
        } 

        private Builder(GetEntityPortraitResponseBody model) {
            this.entityId = model.entityId;
            this.entityType = model.entityType;
            this.sections = model.sections;
            this.workspace = model.workspace;
        } 

        /**
         * <p>The entity identifier.</p>
         * 
         * <strong>example:</strong>
         * <p>c1a2b3c4d5e6f7890</p>
         */
        public Builder entityId(String entityId) {
            this.entityId = entityId;
            return this;
        }

        /**
         * <p>The entity type.</p>
         * 
         * <strong>example:</strong>
         * <p>acs.ack.cluster</p>
         */
        public Builder entityType(String entityType) {
            this.entityType = entityType;
            return this;
        }

        /**
         * <p>The profile sections returned by cognitive dimension. Each section includes the original architecture text, extraction progress, and summary context. The original inspection text is not included here and can be obtained by querying evidence or reasoning.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;dimension&quot;:&quot;infrastructure&quot;,&quot;name&quot;:&quot;基础设施与运行底座&quot;,&quot;content&quot;:&quot;节点池使用按量付费弹性节点。&quot;,&quot;context&quot;:&quot;节点池使用按量付费弹性节点。&quot;,&quot;sourceDocuments&quot;:[{&quot;docSlug&quot;:&quot;vpc-plan&quot;,&quot;title&quot;:&quot;生产集群 VPC 规划&quot;,&quot;source&quot;:&quot;gitops&quot;,&quot;content&quot;:&quot;节点池使用按量付费弹性节点。&quot;}],&quot;extractionStatus&quot;:&quot;ready&quot;,&quot;structuredOutput&quot;:{&quot;nodePool&quot;:&quot;spot&quot;},&quot;isStale&quot;:false,&quot;refreshPaused&quot;:false,&quot;lastRefreshedAt&quot;:&quot;2026-12-01T06:00:00Z&quot;,&quot;unconsolidatedUpdates&quot;:[]}]</p>
         */
        public Builder sections(java.util.List<Sections> sections) {
            this.sections = sections;
            return this;
        }

        /**
         * <p>The workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>prod-cn-beijing</p>
         */
        public Builder workspace(String workspace) {
            this.workspace = workspace;
            return this;
        }

        public GetEntityPortraitResponseBody build() {
            return new GetEntityPortraitResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetEntityPortraitResponseBody} extends {@link TeaModel}
     *
     * <p>GetEntityPortraitResponseBody</p>
     */
    public static class SourceDocuments extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("content")
        private String content;

        @com.aliyun.core.annotation.NameInMap("docSlug")
        private String docSlug;

        @com.aliyun.core.annotation.NameInMap("source")
        private String source;

        @com.aliyun.core.annotation.NameInMap("title")
        private String title;

        private SourceDocuments(Builder builder) {
            this.content = builder.content;
            this.docSlug = builder.docSlug;
            this.source = builder.source;
            this.title = builder.title;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SourceDocuments create() {
            return builder().build();
        }

        /**
         * @return content
         */
        public String getContent() {
            return this.content;
        }

        /**
         * @return docSlug
         */
        public String getDocSlug() {
            return this.docSlug;
        }

        /**
         * @return source
         */
        public String getSource() {
            return this.source;
        }

        /**
         * @return title
         */
        public String getTitle() {
            return this.title;
        }

        public static final class Builder {
            private String content; 
            private String docSlug; 
            private String source; 
            private String title; 

            private Builder() {
            } 

            private Builder(SourceDocuments model) {
                this.content = model.content;
                this.docSlug = model.docSlug;
                this.source = model.source;
                this.title = model.title;
            } 

            /**
             * <p>The original architecture text at the time of writing.</p>
             * 
             * <strong>example:</strong>
             * <p>The node pool uses pay-as-you-go elastic nodes</p>
             */
            public Builder content(String content) {
                this.content = content;
                return this;
            }

            /**
             * <p>The stable name of the architecture document within the dimension.</p>
             * 
             * <strong>example:</strong>
             * <p>vpc-plan</p>
             */
            public Builder docSlug(String docSlug) {
                this.docSlug = docSlug;
                return this;
            }

            /**
             * <p>The source of the architecture document. This is null if no source is provided.</p>
             * 
             * <strong>example:</strong>
             * <p>gitops</p>
             */
            public Builder source(String source) {
                this.source = source;
                return this;
            }

            /**
             * <p>The title of the architecture document. This is null if no title is provided.</p>
             * 
             * <strong>example:</strong>
             * <p>Production cluster VPC planning</p>
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            public SourceDocuments build() {
                return new SourceDocuments(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetEntityPortraitResponseBody} extends {@link TeaModel}
     *
     * <p>GetEntityPortraitResponseBody</p>
     */
    public static class Sections extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("content")
        private String content;

        @com.aliyun.core.annotation.NameInMap("context")
        private String context;

        @com.aliyun.core.annotation.NameInMap("dimension")
        private String dimension;

        @com.aliyun.core.annotation.NameInMap("extractionStatus")
        private String extractionStatus;

        @com.aliyun.core.annotation.NameInMap("factTypes")
        private java.util.List<String> factTypes;

        @com.aliyun.core.annotation.NameInMap("isStale")
        private Boolean isStale;

        @com.aliyun.core.annotation.NameInMap("lastMemorySeenAt")
        private String lastMemorySeenAt;

        @com.aliyun.core.annotation.NameInMap("lastRefreshedAt")
        private String lastRefreshedAt;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("refreshPaused")
        private Boolean refreshPaused;

        @com.aliyun.core.annotation.NameInMap("sourceDocuments")
        private java.util.List<SourceDocuments> sourceDocuments;

        @com.aliyun.core.annotation.NameInMap("structuredOutput")
        private java.util.Map<String, ?> structuredOutput;

        @com.aliyun.core.annotation.NameInMap("tags")
        private java.util.List<String> tags;

        @com.aliyun.core.annotation.NameInMap("unconsolidatedUpdates")
        private java.util.List<String> unconsolidatedUpdates;

        private Sections(Builder builder) {
            this.content = builder.content;
            this.context = builder.context;
            this.dimension = builder.dimension;
            this.extractionStatus = builder.extractionStatus;
            this.factTypes = builder.factTypes;
            this.isStale = builder.isStale;
            this.lastMemorySeenAt = builder.lastMemorySeenAt;
            this.lastRefreshedAt = builder.lastRefreshedAt;
            this.name = builder.name;
            this.refreshPaused = builder.refreshPaused;
            this.sourceDocuments = builder.sourceDocuments;
            this.structuredOutput = builder.structuredOutput;
            this.tags = builder.tags;
            this.unconsolidatedUpdates = builder.unconsolidatedUpdates;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Sections create() {
            return builder().build();
        }

        /**
         * @return content
         */
        public String getContent() {
            return this.content;
        }

        /**
         * @return context
         */
        public String getContext() {
            return this.context;
        }

        /**
         * @return dimension
         */
        public String getDimension() {
            return this.dimension;
        }

        /**
         * @return extractionStatus
         */
        public String getExtractionStatus() {
            return this.extractionStatus;
        }

        /**
         * @return factTypes
         */
        public java.util.List<String> getFactTypes() {
            return this.factTypes;
        }

        /**
         * @return isStale
         */
        public Boolean getIsStale() {
            return this.isStale;
        }

        /**
         * @return lastMemorySeenAt
         */
        public String getLastMemorySeenAt() {
            return this.lastMemorySeenAt;
        }

        /**
         * @return lastRefreshedAt
         */
        public String getLastRefreshedAt() {
            return this.lastRefreshedAt;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return refreshPaused
         */
        public Boolean getRefreshPaused() {
            return this.refreshPaused;
        }

        /**
         * @return sourceDocuments
         */
        public java.util.List<SourceDocuments> getSourceDocuments() {
            return this.sourceDocuments;
        }

        /**
         * @return structuredOutput
         */
        public java.util.Map<String, ?> getStructuredOutput() {
            return this.structuredOutput;
        }

        /**
         * @return tags
         */
        public java.util.List<String> getTags() {
            return this.tags;
        }

        /**
         * @return unconsolidatedUpdates
         */
        public java.util.List<String> getUnconsolidatedUpdates() {
            return this.unconsolidatedUpdates;
        }

        public static final class Builder {
            private String content; 
            private String context; 
            private String dimension; 
            private String extractionStatus; 
            private java.util.List<String> factTypes; 
            private Boolean isStale; 
            private String lastMemorySeenAt; 
            private String lastRefreshedAt; 
            private String name; 
            private Boolean refreshPaused; 
            private java.util.List<SourceDocuments> sourceDocuments; 
            private java.util.Map<String, ?> structuredOutput; 
            private java.util.List<String> tags; 
            private java.util.List<String> unconsolidatedUpdates; 

            private Builder() {
            } 

            private Builder(Sections model) {
                this.content = model.content;
                this.context = model.context;
                this.dimension = model.dimension;
                this.extractionStatus = model.extractionStatus;
                this.factTypes = model.factTypes;
                this.isStale = model.isStale;
                this.lastMemorySeenAt = model.lastMemorySeenAt;
                this.lastRefreshedAt = model.lastRefreshedAt;
                this.name = model.name;
                this.refreshPaused = model.refreshPaused;
                this.sourceDocuments = model.sourceDocuments;
                this.structuredOutput = model.structuredOutput;
                this.tags = model.tags;
                this.unconsolidatedUpdates = model.unconsolidatedUpdates;
            } 

            /**
             * <p>The profile content, which is the same text as the context.</p>
             * 
             * <strong>example:</strong>
             * <p>The node pool uses pay-as-you-go elastic nodes</p>
             */
            public Builder content(String content) {
                this.content = content;
                return this;
            }

            /**
             * <p>The profile context after extraction and summarization. This is an empty string if the summary has not been generated.</p>
             * 
             * <strong>example:</strong>
             * <p>The node pool uses pay-as-you-go elastic nodes</p>
             */
            public Builder context(String context) {
                this.context = context;
                return this;
            }

            /**
             * <p>The dimension identifier.</p>
             * 
             * <strong>example:</strong>
             * <p>infrastructure</p>
             */
            public Builder dimension(String dimension) {
                this.dimension = dimension;
                return this;
            }

            /**
             * <p>The extraction progress. Valid values:</p>
             * <ul>
             * <li>none: No original architecture text is available.</li>
             * <li>pending: The original text is saved, but fact extraction is not complete.</li>
             * <li>extracting: Facts are extracted, but the summary is not up to date.</li>
             * <li>ready: The summary is up to date.</li>
             * <li>failed: The most recent summary refresh failed.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>ready</p>
             */
            public Builder extractionStatus(String extractionStatus) {
                this.extractionStatus = extractionStatus;
                return this;
            }

            /**
             * <p>The fact types read for this dimension.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;observation&quot;]</p>
             */
            public Builder factTypes(java.util.List<String> factTypes) {
                this.factTypes = factTypes;
                return this;
            }

            /**
             * <p>Specifies whether the profile is stale.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder isStale(Boolean isStale) {
                this.isStale = isStale;
                return this;
            }

            /**
             * <p>The memory watermark read by the profile. This is null if the profile has not been refreshed.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-01T11:51:00Z</p>
             */
            public Builder lastMemorySeenAt(String lastMemorySeenAt) {
                this.lastMemorySeenAt = lastMemorySeenAt;
                return this;
            }

            /**
             * <p>The time of the last refresh. This is null if the profile has not been refreshed.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-01T06:00:00Z</p>
             */
            public Builder lastRefreshedAt(String lastRefreshedAt) {
                this.lastRefreshedAt = lastRefreshedAt;
                return this;
            }

            /**
             * <p>The dimension name.</p>
             * 
             * <strong>example:</strong>
             * <p>Infrastructure and runtime foundation</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>Specifies whether the profile refresh is paused.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder refreshPaused(Boolean refreshPaused) {
                this.refreshPaused = refreshPaused;
                return this;
            }

            /**
             * <p>The original architecture documents written for this dimension. Multiple documents can exist for the same dimension. Inspection notes are not included here.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;docSlug&quot;:&quot;vpc-plan&quot;,&quot;title&quot;:&quot;生产集群 VPC 规划&quot;,&quot;source&quot;:&quot;gitops&quot;,&quot;content&quot;:&quot;节点池使用按量付费弹性节点。&quot;}]</p>
             */
            public Builder sourceDocuments(java.util.List<SourceDocuments> sourceDocuments) {
                this.sourceDocuments = sourceDocuments;
                return this;
            }

            /**
             * <p>The structured output. This is null if no structured results are available.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;nodePool&quot;:&quot;spot&quot;}</p>
             */
            public Builder structuredOutput(java.util.Map<String, ?> structuredOutput) {
                this.structuredOutput = structuredOutput;
                return this;
            }

            /**
             * <p>The mental model tags, such as layer:arch and dim:security.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;layer:arch&quot;,&quot;dim:security&quot;]</p>
             */
            public Builder tags(java.util.List<String> tags) {
                this.tags = tags;
                return this;
            }

            /**
             * <p>The updates that have not been consolidated into the profile.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;新增一条节点池说明&quot;]</p>
             */
            public Builder unconsolidatedUpdates(java.util.List<String> unconsolidatedUpdates) {
                this.unconsolidatedUpdates = unconsolidatedUpdates;
                return this;
            }

            public Sections build() {
                return new Sections(this);
            } 

        } 

    }
}

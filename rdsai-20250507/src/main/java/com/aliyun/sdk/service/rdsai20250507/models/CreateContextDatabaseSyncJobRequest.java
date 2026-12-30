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
 * {@link CreateContextDatabaseSyncJobRequest} extends {@link RequestModel}
 *
 * <p>CreateContextDatabaseSyncJobRequest</p>
 */
public class CreateContextDatabaseSyncJobRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CustomMetadataMapping")
    private java.util.Map<String, ?> customMetadataMapping;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Filters")
    private java.util.Map<String, ?> filters;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("JobConfig")
    private java.util.Map<String, ?> jobConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("KnowledgeBaseId")
    private String knowledgeBaseId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String sourceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TargetId")
    private String targetId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TargetKnowledgeBaseId")
    private String targetKnowledgeBaseId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TargetKnowledgeBaseName")
    private String targetKnowledgeBaseName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WorkspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    private CreateContextDatabaseSyncJobRequest(Builder builder) {
        super(builder);
        this.clientToken = builder.clientToken;
        this.customMetadataMapping = builder.customMetadataMapping;
        this.filters = builder.filters;
        this.jobConfig = builder.jobConfig;
        this.knowledgeBaseId = builder.knowledgeBaseId;
        this.name = builder.name;
        this.sourceId = builder.sourceId;
        this.targetId = builder.targetId;
        this.targetKnowledgeBaseId = builder.targetKnowledgeBaseId;
        this.targetKnowledgeBaseName = builder.targetKnowledgeBaseName;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateContextDatabaseSyncJobRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return customMetadataMapping
     */
    public java.util.Map<String, ?> getCustomMetadataMapping() {
        return this.customMetadataMapping;
    }

    /**
     * @return filters
     */
    public java.util.Map<String, ?> getFilters() {
        return this.filters;
    }

    /**
     * @return jobConfig
     */
    public java.util.Map<String, ?> getJobConfig() {
        return this.jobConfig;
    }

    /**
     * @return knowledgeBaseId
     */
    public String getKnowledgeBaseId() {
        return this.knowledgeBaseId;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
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

    /**
     * @return targetKnowledgeBaseId
     */
    public String getTargetKnowledgeBaseId() {
        return this.targetKnowledgeBaseId;
    }

    /**
     * @return targetKnowledgeBaseName
     */
    public String getTargetKnowledgeBaseName() {
        return this.targetKnowledgeBaseName;
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static final class Builder extends Request.Builder<CreateContextDatabaseSyncJobRequest, Builder> {
        private String clientToken; 
        private java.util.Map<String, ?> customMetadataMapping; 
        private java.util.Map<String, ?> filters; 
        private java.util.Map<String, ?> jobConfig; 
        private String knowledgeBaseId; 
        private String name; 
        private String sourceId; 
        private String targetId; 
        private String targetKnowledgeBaseId; 
        private String targetKnowledgeBaseName; 
        private String workspaceId; 

        private Builder() {
            super();
        } 

        private Builder(CreateContextDatabaseSyncJobRequest request) {
            super(request);
            this.clientToken = request.clientToken;
            this.customMetadataMapping = request.customMetadataMapping;
            this.filters = request.filters;
            this.jobConfig = request.jobConfig;
            this.knowledgeBaseId = request.knowledgeBaseId;
            this.name = request.name;
            this.sourceId = request.sourceId;
            this.targetId = request.targetId;
            this.targetKnowledgeBaseId = request.targetKnowledgeBaseId;
            this.targetKnowledgeBaseName = request.targetKnowledgeBaseName;
            this.workspaceId = request.workspaceId;
        } 

        /**
         * <p>The idempotence token.</p>
         * 
         * <strong>example:</strong>
         * <p>sync-connection-20260923-001</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The task-level custom metadata mapping, which is an optional JSON object. The key is the metadata field name of the written document, and the value is {&quot;from&quot;: &quot;<source field>&quot;}, indicating that the metadata field takes the corresponding attribute of the source document. Constants or arrays are not supported. Currently referable source fields include source.title (title), source.origin (source platform), source.sourceCreatedAt (source creation time), and source.sourceUpdatedAt (source update time), subject to the fields actually declared by the source plugin. A maximum of 32 keys are allowed, and the key length cannot exceed 64 characters. System-reserved keys (source_type, content_hash, snapshot_id, toc_path, source_url) cannot be used. The custom mapping takes effect after being merged with the source default mapping, and the custom mapping prevails for the same key. The final effective complete mapping can be viewed through the MetadataMapping returned by the query API. If the mapping is invalid, InvalidParameter is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Document title&quot;:{&quot;from&quot;:&quot;source.title&quot;}}</p>
         */
        public Builder customMetadataMapping(java.util.Map<String, ?> customMetadataMapping) {
            String customMetadataMappingShrink = shrink(customMetadataMapping, "CustomMetadataMapping", "json");
            this.putQueryParameter("CustomMetadataMapping", customMetadataMappingShrink);
            this.customMetadataMapping = customMetadataMapping;
            return this;
        }

        /**
         * <p>The filter conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;include&quot;:[&quot;/R&amp;D documents/<strong>&quot;],&quot;exclude&quot;:[&quot;/Archived documents/</strong>&quot;],&quot;excludedDocumentIds&quot;:[],&quot;sizeLimit&quot;:2147483648,&quot;typeAllowlist&quot;:[&quot;docx&quot;,&quot;pdf&quot;]}</p>
         */
        public Builder filters(java.util.Map<String, ?> filters) {
            String filtersShrink = shrink(filters, "Filters", "json");
            this.putQueryParameter("Filters", filtersShrink);
            this.filters = filters;
            return this;
        }

        /**
         * <p>The task configuration, which is an optional JSON object. Currently, only the nodeSync (source directory node synchronization) field is supported. The structure is {&quot;nodeSync&quot;: {&quot;structureMode&quot;: ..., &quot;structureConflict&quot;: ..., &quot;sourceDeletion&quot;: ...}}. All three sub-fields are optional and take default values when omitted. structureMode specifies the directory structure mode. flat (default) does not retain the source directory hierarchy, and documents are written directly to the target knowledge base. source-tree creates a folder hierarchy in the target knowledge base according to the source directory structure and attaches documents, which requires source plugin support. structureConflict specifies the target-side structure conflict policy and takes effect only under source-tree. preserve-user (default) retains the node names or locations modified by the user on the target side without overwriting them with source values. source-wins overwrites the names and locations on the target side based on the source. sourceDeletion specifies the source deletion policy. keep (default) retains the target-side content after the source node is deleted. delete-confirmed synchronously deletes the corresponding content on the target side after confirming that the source node is deleted, which requires source plugin support. If the structure is invalid, contains fields other than nodeSync, the values are out of the optional range, or the source plugin does not support the selected mode, InvalidParameter is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;nodeSync&quot;:{&quot;structureMode&quot;:&quot;source-tree&quot;,&quot;structureConflict&quot;:&quot;preserve-user&quot;,&quot;sourceDeletion&quot;:&quot;keep&quot;}}</p>
         */
        public Builder jobConfig(java.util.Map<String, ?> jobConfig) {
            String jobConfigShrink = shrink(jobConfig, "JobConfig", "json");
            this.putQueryParameter("JobConfig", jobConfigShrink);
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
            this.putQueryParameter("KnowledgeBaseId", knowledgeBaseId);
            this.knowledgeBaseId = knowledgeBaseId;
            return this;
        }

        /**
         * <p>The name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>R&amp;D team document import</p>
         */
        public Builder name(String name) {
            this.putQueryParameter("Name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The data source ID, which is a system-generated UUID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>550e8400-e29b-41d4-a716-446655440000</p>
         */
        public Builder sourceId(String sourceId) {
            this.putQueryParameter("SourceId", sourceId);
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
            this.putQueryParameter("TargetId", targetId);
            this.targetId = targetId;
            return this;
        }

        /**
         * <p>The target knowledge base ID.</p>
         * 
         * <strong>example:</strong>
         * <p>id-001</p>
         */
        public Builder targetKnowledgeBaseId(String targetKnowledgeBaseId) {
            this.putQueryParameter("TargetKnowledgeBaseId", targetKnowledgeBaseId);
            this.targetKnowledgeBaseId = targetKnowledgeBaseId;
            return this;
        }

        /**
         * <p>The target knowledge base name.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample name</p>
         */
        public Builder targetKnowledgeBaseName(String targetKnowledgeBaseName) {
            this.putQueryParameter("TargetKnowledgeBaseName", targetKnowledgeBaseName);
            this.targetKnowledgeBaseName = targetKnowledgeBaseName;
            return this;
        }

        /**
         * <p>The workspace ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ws-as1llqmkol****</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.putQueryParameter("WorkspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        @Override
        public CreateContextDatabaseSyncJobRequest build() {
            return new CreateContextDatabaseSyncJobRequest(this);
        } 

    } 

}

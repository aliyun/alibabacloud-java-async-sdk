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
 * {@link WriteEntityPortraitRequest} extends {@link RequestModel}
 *
 * <p>WriteEntityPortraitRequest</p>
 */
public class WriteEntityPortraitRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspace;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("entityType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String entityType;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("entityId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String entityId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("content")
    @com.aliyun.core.annotation.Validation(required = true)
    private String content;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("dimension")
    @com.aliyun.core.annotation.Validation(required = true)
    private String dimension;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("docSlug")
    private String docSlug;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("kind")
    @com.aliyun.core.annotation.Validation(required = true)
    private String kind;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("occurredAt")
    private String occurredAt;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("source")
    private String source;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("syncIngest")
    private Boolean syncIngest;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("title")
    private String title;

    private WriteEntityPortraitRequest(Builder builder) {
        super(builder);
        this.workspace = builder.workspace;
        this.entityType = builder.entityType;
        this.entityId = builder.entityId;
        this.content = builder.content;
        this.dimension = builder.dimension;
        this.docSlug = builder.docSlug;
        this.kind = builder.kind;
        this.occurredAt = builder.occurredAt;
        this.source = builder.source;
        this.syncIngest = builder.syncIngest;
        this.title = builder.title;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static WriteEntityPortraitRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    /**
     * @return entityType
     */
    public String getEntityType() {
        return this.entityType;
    }

    /**
     * @return entityId
     */
    public String getEntityId() {
        return this.entityId;
    }

    /**
     * @return content
     */
    public String getContent() {
        return this.content;
    }

    /**
     * @return dimension
     */
    public String getDimension() {
        return this.dimension;
    }

    /**
     * @return docSlug
     */
    public String getDocSlug() {
        return this.docSlug;
    }

    /**
     * @return kind
     */
    public String getKind() {
        return this.kind;
    }

    /**
     * @return occurredAt
     */
    public String getOccurredAt() {
        return this.occurredAt;
    }

    /**
     * @return source
     */
    public String getSource() {
        return this.source;
    }

    /**
     * @return syncIngest
     */
    public Boolean getSyncIngest() {
        return this.syncIngest;
    }

    /**
     * @return title
     */
    public String getTitle() {
        return this.title;
    }

    public static final class Builder extends Request.Builder<WriteEntityPortraitRequest, Builder> {
        private String workspace; 
        private String entityType; 
        private String entityId; 
        private String content; 
        private String dimension; 
        private String docSlug; 
        private String kind; 
        private String occurredAt; 
        private String source; 
        private Boolean syncIngest; 
        private String title; 

        private Builder() {
            super();
        } 

        private Builder(WriteEntityPortraitRequest request) {
            super(request);
            this.workspace = request.workspace;
            this.entityType = request.entityType;
            this.entityId = request.entityId;
            this.content = request.content;
            this.dimension = request.dimension;
            this.docSlug = request.docSlug;
            this.kind = request.kind;
            this.occurredAt = request.occurredAt;
            this.source = request.source;
            this.syncIngest = request.syncIngest;
            this.title = request.title;
        } 

        /**
         * <p>The workspace.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>prod-cn-beijing</p>
         */
        public Builder workspace(String workspace) {
            this.putPathParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        /**
         * <p>The entity type.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>acs.ack.cluster</p>
         */
        public Builder entityType(String entityType) {
            this.putPathParameter("entityType", entityType);
            this.entityType = entityType;
            return this;
        }

        /**
         * <p>The entity identifier.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>c1a2b3c4d5e6f7890</p>
         */
        public Builder entityId(String entityId) {
            this.putPathParameter("entityId", entityId);
            this.entityId = entityId;
            return this;
        }

        /**
         * <p>The inspection raw text or architecture description.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>The node pool uses pay-as-you-go elastic nodes</p>
         */
        public Builder content(String content) {
            this.putBodyParameter("content", content);
            this.content = content;
            return this;
        }

        /**
         * <p>The cognitive dimension identifier. Valid values: user_input, infrastructure, compute, workload, delivery, dependency, security, resilience, and observability.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>infrastructure</p>
         */
        public Builder dimension(String dimension) {
            this.putBodyParameter("dimension", dimension);
            this.dimension = dimension;
            return this;
        }

        /**
         * <p>The stable name of the architecture document within the dimension. This parameter is required for arch and a 422 error is returned if it is missing. This parameter is ignored when inspection is passed.</p>
         * 
         * <strong>example:</strong>
         * <p>vpc-plan</p>
         */
        public Builder docSlug(String docSlug) {
            this.putBodyParameter("docSlug", docSlug);
            this.docSlug = docSlug;
            return this;
        }

        /**
         * <p>The material type. inspection indicates inspection raw text, and arch indicates architecture documents.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>inspection</p>
         */
        public Builder kind(String kind) {
            this.putBodyParameter("kind", kind);
            this.kind = kind;
            return this;
        }

        /**
         * <p>The time when the inspection occurred, in UTC. This parameter is used only for inspection. If you do not specify this parameter, the current server time is used. This parameter is ignored when arch is passed.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-01T06:00:00Z</p>
         */
        public Builder occurredAt(String occurredAt) {
            this.putBodyParameter("occurredAt", occurredAt);
            this.occurredAt = occurredAt;
            return this;
        }

        /**
         * <p>The source of the architecture document, such as gitops, wiki, or manual. This parameter is used only for arch. Default value: manual. This parameter is ignored when inspection is passed.</p>
         * 
         * <strong>example:</strong>
         * <p>manual</p>
         */
        public Builder source(String source) {
            this.putBodyParameter("source", source);
            this.source = source;
            return this;
        }

        /**
         * <p>Reserved for compatibility. Architecture fact extraction is always completed before this call returns, and summary refresh starts immediately. This field no longer delays these two steps. Default value: false. When a 200 status code is returned, the summary is usually not yet complete.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder syncIngest(Boolean syncIngest) {
            this.putBodyParameter("syncIngest", syncIngest);
            this.syncIngest = syncIngest;
            return this;
        }

        /**
         * <p>The title of the architecture document. This parameter is used only for arch and is ignored when inspection is passed.</p>
         * 
         * <strong>example:</strong>
         * <p>Production cluster VPC planning</p>
         */
        public Builder title(String title) {
            this.putBodyParameter("title", title);
            this.title = title;
            return this;
        }

        @Override
        public WriteEntityPortraitRequest build() {
            return new WriteEntityPortraitRequest(this);
        } 

    } 

}

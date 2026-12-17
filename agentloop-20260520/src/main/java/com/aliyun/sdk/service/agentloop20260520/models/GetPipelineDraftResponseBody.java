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
 * {@link GetPipelineDraftResponseBody} extends {@link TeaModel}
 *
 * <p>GetPipelineDraftResponseBody</p>
 */
public class GetPipelineDraftResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("createTime")
    private String createTime;

    @com.aliyun.core.annotation.NameInMap("draftId")
    private String draftId;

    @com.aliyun.core.annotation.NameInMap("draftType")
    private String draftType;

    @com.aliyun.core.annotation.NameInMap("payload")
    private Object payload;

    @com.aliyun.core.annotation.NameInMap("pipelineName")
    private String pipelineName;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("summary")
    private Object summary;

    @com.aliyun.core.annotation.NameInMap("updateTime")
    private String updateTime;

    private GetPipelineDraftResponseBody(Builder builder) {
        this.createTime = builder.createTime;
        this.draftId = builder.draftId;
        this.draftType = builder.draftType;
        this.payload = builder.payload;
        this.pipelineName = builder.pipelineName;
        this.requestId = builder.requestId;
        this.summary = builder.summary;
        this.updateTime = builder.updateTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetPipelineDraftResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return createTime
     */
    public String getCreateTime() {
        return this.createTime;
    }

    /**
     * @return draftId
     */
    public String getDraftId() {
        return this.draftId;
    }

    /**
     * @return draftType
     */
    public String getDraftType() {
        return this.draftType;
    }

    /**
     * @return payload
     */
    public Object getPayload() {
        return this.payload;
    }

    /**
     * @return pipelineName
     */
    public String getPipelineName() {
        return this.pipelineName;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return summary
     */
    public Object getSummary() {
        return this.summary;
    }

    /**
     * @return updateTime
     */
    public String getUpdateTime() {
        return this.updateTime;
    }

    public static final class Builder {
        private String createTime; 
        private String draftId; 
        private String draftType; 
        private Object payload; 
        private String pipelineName; 
        private String requestId; 
        private Object summary; 
        private String updateTime; 

        private Builder() {
        } 

        private Builder(GetPipelineDraftResponseBody model) {
            this.createTime = model.createTime;
            this.draftId = model.draftId;
            this.draftType = model.draftType;
            this.payload = model.payload;
            this.pipelineName = model.pipelineName;
            this.requestId = model.requestId;
            this.summary = model.summary;
            this.updateTime = model.updateTime;
        } 

        /**
         * <p>The creation time of the draft in UTC RFC 3339 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-10T02:00:00Z</p>
         */
        public Builder createTime(String createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>The unique identifier of the draft. For published snapshots, use published:<pipelineName>.</p>
         * 
         * <strong>example:</strong>
         * <p>published:my-pipeline</p>
         */
        public Builder draftId(String draftId) {
            this.draftId = draftId;
            return this;
        }

        /**
         * <p>The draft type. DRAFT indicates an unpublished draft, and PUBLISHED indicates a published snapshot.</p>
         * 
         * <strong>example:</strong>
         * <p>PUBLISHED</p>
         */
        public Builder draftType(String draftType) {
            this.draftType = draftType;
            return this;
        }

        /**
         * <p>The full JSON content of the draft, which is used to restore the editing state.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;version&quot;:1,&quot;taskId&quot;:&quot;task-uuid-1&quot;,&quot;scope&quot;:{&quot;regionId&quot;:&quot;cn-hangzhou&quot;,&quot;agentSpaceName&quot;:&quot;my-agent-space&quot;,&quot;sourceProject&quot;:&quot;demo-project&quot;,&quot;sourceLogstore&quot;:&quot;demo-logstore&quot;,&quot;modeKey&quot;:&quot;create&quot;},&quot;rowModel&quot;:&quot;trace&quot;,&quot;fieldRecords&quot;:{},&quot;createdAt&quot;:1796868000000,&quot;updatedAt&quot;:1796868300000}</p>
         */
        public Builder payload(Object payload) {
            this.payload = payload;
            return this;
        }

        /**
         * <p>The name of the associated pipeline. An empty string is returned for newly created drafts.</p>
         * 
         * <strong>example:</strong>
         * <p>my-pipeline</p>
         */
        public Builder pipelineName(String pipelineName) {
            this.pipelineName = pipelineName;
            return this;
        }

        /**
         * <p>The request ID used to trace the call.</p>
         * 
         * <strong>example:</strong>
         * <p>9ACFB10A-1B2C-4D4E-8F60-0123456789AB</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The lightweight JSON summary used to display the draft, which includes information such as the source, number of fields, and time.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;rowModel&quot;:&quot;trace&quot;,&quot;sourceProject&quot;:&quot;demo-project&quot;,&quot;sourceLogstore&quot;:&quot;demo-logstore&quot;,&quot;modeKey&quot;:&quot;create&quot;,&quot;totalFields&quot;:0,&quot;pickerRecordCount&quot;:0,&quot;previewNames&quot;:&quot;&quot;,&quot;hasEntryState&quot;:false,&quot;createdAt&quot;:1796868000000,&quot;updatedAt&quot;:1796868300000}</p>
         */
        public Builder summary(Object summary) {
            this.summary = summary;
            return this;
        }

        /**
         * <p>The time when the draft was last saved in UTC RFC 3339 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-10T02:05:00Z</p>
         */
        public Builder updateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }

        public GetPipelineDraftResponseBody build() {
            return new GetPipelineDraftResponseBody(this);
        } 

    } 

}

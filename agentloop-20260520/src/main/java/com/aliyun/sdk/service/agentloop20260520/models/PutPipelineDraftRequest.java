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
 * {@link PutPipelineDraftRequest} extends {@link RequestModel}
 *
 * <p>PutPipelineDraftRequest</p>
 */
public class PutPipelineDraftRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("agentSpace")
    private String agentSpace;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("draftId")
    private String draftId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("draftType")
    private String draftType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("payload")
    private Object payload;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("pipelineName")
    private String pipelineName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("summary")
    private Object summary;

    private PutPipelineDraftRequest(Builder builder) {
        super(builder);
        this.agentSpace = builder.agentSpace;
        this.draftId = builder.draftId;
        this.draftType = builder.draftType;
        this.payload = builder.payload;
        this.pipelineName = builder.pipelineName;
        this.summary = builder.summary;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static PutPipelineDraftRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return agentSpace
     */
    public String getAgentSpace() {
        return this.agentSpace;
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
     * @return summary
     */
    public Object getSummary() {
        return this.summary;
    }

    public static final class Builder extends Request.Builder<PutPipelineDraftRequest, Builder> {
        private String agentSpace; 
        private String draftId; 
        private String draftType; 
        private Object payload; 
        private String pipelineName; 
        private Object summary; 

        private Builder() {
            super();
        } 

        private Builder(PutPipelineDraftRequest request) {
            super(request);
            this.agentSpace = request.agentSpace;
            this.draftId = request.draftId;
            this.draftType = request.draftType;
            this.payload = request.payload;
            this.pipelineName = request.pipelineName;
            this.summary = request.summary;
        } 

        /**
         * <p>The AgentSpace name.</p>
         * 
         * <strong>example:</strong>
         * <p>my-agent-space</p>
         */
        public Builder agentSpace(String agentSpace) {
            this.putPathParameter("agentSpace", agentSpace);
            this.agentSpace = agentSpace;
            return this;
        }

        /**
         * <p>The unique identifier of the draft. For published snapshots, use published:<pipelineName>.</p>
         * 
         * <strong>example:</strong>
         * <p>task-uuid-1</p>
         */
        public Builder draftId(String draftId) {
            this.putPathParameter("draftId", draftId);
            this.draftId = draftId;
            return this;
        }

        /**
         * <p>The draft type. DRAFT indicates an unpublished draft, and PUBLISHED indicates a published snapshot. If omitted, the default value is DRAFT.</p>
         * 
         * <strong>example:</strong>
         * <p>PUBLISHED</p>
         */
        public Builder draftType(String draftType) {
            this.putBodyParameter("draftType", draftType);
            this.draftType = draftType;
            return this;
        }

        /**
         * <p>The full JSON content of the draft used to restore the editing state. Maximum size: 2 MiB.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;version&quot;:1,&quot;taskId&quot;:&quot;task-uuid-1&quot;,&quot;scope&quot;:{&quot;regionId&quot;:&quot;cn-hangzhou&quot;,&quot;agentSpaceName&quot;:&quot;my-agent-space&quot;,&quot;sourceProject&quot;:&quot;demo-project&quot;,&quot;sourceLogstore&quot;:&quot;demo-logstore&quot;,&quot;modeKey&quot;:&quot;create&quot;},&quot;rowModel&quot;:&quot;trace&quot;,&quot;fieldRecords&quot;:{},&quot;createdAt&quot;:1796868000000,&quot;updatedAt&quot;:1796868300000}</p>
         */
        public Builder payload(Object payload) {
            this.putBodyParameter("payload", payload);
            this.payload = payload;
            return this;
        }

        /**
         * <p>The associated pipeline name. This parameter is required for PUBLISHED and must be omitted or left as an empty string for DRAFT.</p>
         * 
         * <strong>example:</strong>
         * <p>my-pipeline</p>
         */
        public Builder pipelineName(String pipelineName) {
            this.putBodyParameter("pipelineName", pipelineName);
            this.pipelineName = pipelineName;
            return this;
        }

        /**
         * <p>The optional JSON summary used to display information such as the source and field count. Maximum size: 16 KiB. If omitted, the server extracts it from the full content.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;rowModel&quot;:&quot;trace&quot;,&quot;sourceProject&quot;:&quot;demo-project&quot;,&quot;sourceLogstore&quot;:&quot;demo-logstore&quot;,&quot;modeKey&quot;:&quot;create&quot;,&quot;totalFields&quot;:0,&quot;pickerRecordCount&quot;:0,&quot;previewNames&quot;:&quot;&quot;,&quot;hasEntryState&quot;:false,&quot;createdAt&quot;:1796868000000,&quot;updatedAt&quot;:1796868300000}</p>
         */
        public Builder summary(Object summary) {
            this.putBodyParameter("summary", summary);
            this.summary = summary;
            return this;
        }

        @Override
        public PutPipelineDraftRequest build() {
            return new PutPipelineDraftRequest(this);
        } 

    } 

}

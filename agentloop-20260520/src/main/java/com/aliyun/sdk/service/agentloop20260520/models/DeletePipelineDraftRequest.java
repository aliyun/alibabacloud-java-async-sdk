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
 * {@link DeletePipelineDraftRequest} extends {@link RequestModel}
 *
 * <p>DeletePipelineDraftRequest</p>
 */
public class DeletePipelineDraftRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("agentSpace")
    private String agentSpace;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("draftId")
    private String draftId;

    private DeletePipelineDraftRequest(Builder builder) {
        super(builder);
        this.agentSpace = builder.agentSpace;
        this.draftId = builder.draftId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeletePipelineDraftRequest create() {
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

    public static final class Builder extends Request.Builder<DeletePipelineDraftRequest, Builder> {
        private String agentSpace; 
        private String draftId; 

        private Builder() {
            super();
        } 

        private Builder(DeletePipelineDraftRequest request) {
            super(request);
            this.agentSpace = request.agentSpace;
            this.draftId = request.draftId;
        } 

        /**
         * <p>The name of the AgentSpace.</p>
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
         * <p>The unique identifier of the draft to be deleted. For published snapshots, use published:<pipelineName>.</p>
         * 
         * <strong>example:</strong>
         * <p>task-uuid-1</p>
         */
        public Builder draftId(String draftId) {
            this.putPathParameter("draftId", draftId);
            this.draftId = draftId;
            return this;
        }

        @Override
        public DeletePipelineDraftRequest build() {
            return new DeletePipelineDraftRequest(this);
        } 

    } 

}

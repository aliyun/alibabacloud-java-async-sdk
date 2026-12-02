// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.wyota20210420.models;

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
 * {@link DeleteTerminalPolicyRequest} extends {@link RequestModel}
 *
 * <p>DeleteTerminalPolicyRequest</p>
 */
public class DeleteTerminalPolicyRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("TerminalPolicyId")
    private String terminalPolicyId;

    private DeleteTerminalPolicyRequest(Builder builder) {
        super(builder);
        this.terminalPolicyId = builder.terminalPolicyId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteTerminalPolicyRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return terminalPolicyId
     */
    public String getTerminalPolicyId() {
        return this.terminalPolicyId;
    }

    public static final class Builder extends Request.Builder<DeleteTerminalPolicyRequest, Builder> {
        private String terminalPolicyId; 

        private Builder() {
            super();
        } 

        private Builder(DeleteTerminalPolicyRequest request) {
            super(request);
            this.terminalPolicyId = request.terminalPolicyId;
        } 

        /**
         * <p>The ID of the endpoint policy to delete.</p>
         * 
         * <strong>example:</strong>
         * <p>tp-********************</p>
         */
        public Builder terminalPolicyId(String terminalPolicyId) {
            this.putBodyParameter("TerminalPolicyId", terminalPolicyId);
            this.terminalPolicyId = terminalPolicyId;
            return this;
        }

        @Override
        public DeleteTerminalPolicyRequest build() {
            return new DeleteTerminalPolicyRequest(this);
        } 

    } 

}

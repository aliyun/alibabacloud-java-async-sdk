// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cbn20170912.models;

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
 * {@link DeleteTransitRouterPolicyTableRequest} extends {@link RequestModel}
 *
 * <p>DeleteTransitRouterPolicyTableRequest</p>
 */
public class DeleteTransitRouterPolicyTableRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DryRun")
    private Boolean dryRun;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PolicyTableId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String policyTableId;

    private DeleteTransitRouterPolicyTableRequest(Builder builder) {
        super(builder);
        this.clientToken = builder.clientToken;
        this.dryRun = builder.dryRun;
        this.policyTableId = builder.policyTableId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteTransitRouterPolicyTableRequest create() {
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
     * @return dryRun
     */
    public Boolean getDryRun() {
        return this.dryRun;
    }

    /**
     * @return policyTableId
     */
    public String getPolicyTableId() {
        return this.policyTableId;
    }

    public static final class Builder extends Request.Builder<DeleteTransitRouterPolicyTableRequest, Builder> {
        private String clientToken; 
        private Boolean dryRun; 
        private String policyTableId; 

        private Builder() {
            super();
        } 

        private Builder(DeleteTransitRouterPolicyTableRequest request) {
            super(request);
            this.clientToken = request.clientToken;
            this.dryRun = request.dryRun;
            this.policyTableId = request.policyTableId;
        } 

        /**
         * <p>The client token that is used to ensure the idempotence of the request. You can use the client to generate the value, but you must ensure that it is unique among different requests. The client token can contain only ASCII characters.</p>
         * <blockquote>
         * <p>If you do not specify this parameter, the system uses the <strong>RequestId</strong> of the API request as the <strong>ClientToken</strong>. The <strong>RequestId</strong> may vary with each API request.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>02fb3da4****</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>Specifies whether to perform a dry run on the request. A dry run checks whether the required parameters are specified and validates the request format, permissions, and instance status. Valid values:</p>
         * <ul>
         * <li><strong>false</strong> (default): sends a normal request. If the request passes the dry run, the policy route table is deleted.</li>
         * <li><strong>true</strong>: sends a dry run request. If the request passes the dry run, the system returns the ID of the request and the policy route table is not deleted. If the request fails the dry run, the system returns an error message.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder dryRun(Boolean dryRun) {
            this.putQueryParameter("DryRun", dryRun);
            this.dryRun = dryRun;
            return this;
        }

        /**
         * <p>The instance ID of the policy routing table.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ptbl-abc123xyz</p>
         */
        public Builder policyTableId(String policyTableId) {
            this.putQueryParameter("PolicyTableId", policyTableId);
            this.policyTableId = policyTableId;
            return this;
        }

        @Override
        public DeleteTransitRouterPolicyTableRequest build() {
            return new DeleteTransitRouterPolicyTableRequest(this);
        } 

    } 

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link DeleteUserClawRequest} extends {@link RequestModel}
 *
 * <p>DeleteUserClawRequest</p>
 */
public class DeleteUserClawRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClawId")
    private String clawId;

    private DeleteUserClawRequest(Builder builder) {
        super(builder);
        this.clawId = builder.clawId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteUserClawRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clawId
     */
    public String getClawId() {
        return this.clawId;
    }

    public static final class Builder extends Request.Builder<DeleteUserClawRequest, Builder> {
        private String clawId; 

        private Builder() {
            super();
        } 

        private Builder(DeleteUserClawRequest request) {
            super(request);
            this.clawId = request.clawId;
        } 

        /**
         * <p>The unique ID of the SasClaw instance to be deleted. The ID is a 32-character hexadecimal string without hyphens, formatted as a UUID. This parameter is required. If it is empty, a PARAM_ERROR error is returned. If the instance does not exist or does not belong to the current account, a NOT_FOUND error is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>b7e2f9a4c1d84e6f9a0b3c5d7e8f1a2b</p>
         */
        public Builder clawId(String clawId) {
            this.putQueryParameter("ClawId", clawId);
            this.clawId = clawId;
            return this;
        }

        @Override
        public DeleteUserClawRequest build() {
            return new DeleteUserClawRequest(this);
        } 

    } 

}

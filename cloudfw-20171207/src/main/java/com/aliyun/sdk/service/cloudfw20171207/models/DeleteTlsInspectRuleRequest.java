// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cloudfw20171207.models;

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
 * {@link DeleteTlsInspectRuleRequest} extends {@link RequestModel}
 *
 * <p>DeleteTlsInspectRuleRequest</p>
 */
public class DeleteTlsInspectRuleRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TlsInspectRuleId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String tlsInspectRuleId;

    private DeleteTlsInspectRuleRequest(Builder builder) {
        super(builder);
        this.tlsInspectRuleId = builder.tlsInspectRuleId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteTlsInspectRuleRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return tlsInspectRuleId
     */
    public String getTlsInspectRuleId() {
        return this.tlsInspectRuleId;
    }

    public static final class Builder extends Request.Builder<DeleteTlsInspectRuleRequest, Builder> {
        private String tlsInspectRuleId; 

        private Builder() {
            super();
        } 

        private Builder(DeleteTlsInspectRuleRequest request) {
            super(request);
            this.tlsInspectRuleId = request.tlsInspectRuleId;
        } 

        /**
         * <p>The ID of the TLS inspection policy.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>tir-ed0db721f*****ab262</p>
         */
        public Builder tlsInspectRuleId(String tlsInspectRuleId) {
            this.putQueryParameter("TlsInspectRuleId", tlsInspectRuleId);
            this.tlsInspectRuleId = tlsInspectRuleId;
            return this;
        }

        @Override
        public DeleteTlsInspectRuleRequest build() {
            return new DeleteTlsInspectRuleRequest(this);
        } 

    } 

}

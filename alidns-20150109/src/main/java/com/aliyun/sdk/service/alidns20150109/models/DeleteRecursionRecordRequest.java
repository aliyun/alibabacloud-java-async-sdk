// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.alidns20150109.models;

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
 * {@link DeleteRecursionRecordRequest} extends {@link RequestModel}
 *
 * <p>DeleteRecursionRecordRequest</p>
 */
public class DeleteRecursionRecordRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RecordId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String recordId;

    private DeleteRecursionRecordRequest(Builder builder) {
        super(builder);
        this.clientToken = builder.clientToken;
        this.recordId = builder.recordId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteRecursionRecordRequest create() {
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
     * @return recordId
     */
    public String getRecordId() {
        return this.recordId;
    }

    public static final class Builder extends Request.Builder<DeleteRecursionRecordRequest, Builder> {
        private String clientToken; 
        private String recordId; 

        private Builder() {
            super();
        } 

        private Builder(DeleteRecursionRecordRequest request) {
            super(request);
            this.clientToken = request.clientToken;
            this.recordId = request.recordId;
        } 

        /**
         * <p>The client token that ensures the idempotence of the request. The client generates this value. It must be unique across requests. The value can be up to 64 ASCII characters long.</p>
         * 
         * <strong>example:</strong>
         * <p>21079fa016944979537637959d09bc</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The ID of the DNS record. This is the unique identifier for the record.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>17432432424</p>
         */
        public Builder recordId(String recordId) {
            this.putQueryParameter("RecordId", recordId);
            this.recordId = recordId;
            return this;
        }

        @Override
        public DeleteRecursionRecordRequest build() {
            return new DeleteRecursionRecordRequest(this);
        } 

    } 

}

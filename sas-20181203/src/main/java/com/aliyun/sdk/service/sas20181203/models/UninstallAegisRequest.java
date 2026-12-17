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
 * {@link UninstallAegisRequest} extends {@link RequestModel}
 *
 * <p>UninstallAegisRequest</p>
 */
public class UninstallAegisRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Reason")
    private String reason;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Uuids")
    @com.aliyun.core.annotation.Validation(required = true)
    private String uuids;

    private UninstallAegisRequest(Builder builder) {
        super(builder);
        this.reason = builder.reason;
        this.uuids = builder.uuids;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UninstallAegisRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return reason
     */
    public String getReason() {
        return this.reason;
    }

    /**
     * @return uuids
     */
    public String getUuids() {
        return this.uuids;
    }

    public static final class Builder extends Request.Builder<UninstallAegisRequest, Builder> {
        private String reason; 
        private String uuids; 

        private Builder() {
            super();
        } 

        private Builder(UninstallAegisRequest request) {
            super(request);
            this.reason = request.reason;
            this.uuids = request.uuids;
        } 

        /**
         * <p>The reason for performing the current operation.</p>
         * 
         * <strong>example:</strong>
         * <p>already config in another way</p>
         */
        public Builder reason(String reason) {
            this.putQueryParameter("Reason", reason);
            this.reason = reason;
            return this;
        }

        /**
         * <p>The list of UUIDs of the client machines to uninstall. Separate multiple UUIDs with commas.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>f56406cb-916d-42db-b6f7-2ff79e34****</p>
         */
        public Builder uuids(String uuids) {
            this.putQueryParameter("Uuids", uuids);
            this.uuids = uuids;
            return this;
        }

        @Override
        public UninstallAegisRequest build() {
            return new UninstallAegisRequest(this);
        } 

    } 

}

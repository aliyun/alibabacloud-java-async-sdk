// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.bssopenapi20171214.models;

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
 * {@link SetResellerUserStatusRequest} extends {@link RequestModel}
 *
 * <p>SetResellerUserStatusRequest</p>
 */
public class SetResellerUserStatusRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BusinessType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String businessType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String ownerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Status")
    @com.aliyun.core.annotation.Validation(required = true)
    private String status;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StopMode")
    private String stopMode;

    private SetResellerUserStatusRequest(Builder builder) {
        super(builder);
        this.businessType = builder.businessType;
        this.ownerId = builder.ownerId;
        this.status = builder.status;
        this.stopMode = builder.stopMode;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SetResellerUserStatusRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return businessType
     */
    public String getBusinessType() {
        return this.businessType;
    }

    /**
     * @return ownerId
     */
    public String getOwnerId() {
        return this.ownerId;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return stopMode
     */
    public String getStopMode() {
        return this.stopMode;
    }

    public static final class Builder extends Request.Builder<SetResellerUserStatusRequest, Builder> {
        private String businessType; 
        private String ownerId; 
        private String status; 
        private String stopMode; 

        private Builder() {
            super();
        } 

        private Builder(SetResellerUserStatusRequest request) {
            super(request);
            this.businessType = request.businessType;
            this.ownerId = request.ownerId;
            this.status = request.status;
            this.stopMode = request.stopMode;
        } 

        /**
         * <p>The business type. Valid values:</p>
         * <ul>
         * <li>FREEZE: User freeze.</li>
         * <li>TRUSTEESHIP: User trusteeship.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>FREEZE</p>
         */
        public Builder businessType(String businessType) {
            this.putQueryParameter("BusinessType", businessType);
            this.businessType = businessType;
            return this;
        }

        /**
         * <p>This parameter is required.</p>
         */
        public Builder ownerId(String ownerId) {
            this.putQueryParameter("OwnerId", ownerId);
            this.ownerId = ownerId;
            return this;
        }

        /**
         * <p>The user status to set. Valid values:</p>
         * <ul>
         * <li>Freeze: The frozen status.</li>
         * <li>Thaw: The unfrozen status.</li>
         * <li>Trusteeship: The trusteeship status.</li>
         * <li>TrusteeshipCancel: The non-trusteeship status.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Freeze</p>
         */
        public Builder status(String status) {
            this.putQueryParameter("Status", status);
            this.status = status;
            return this;
        }

        /**
         * <p>The shutdown mode. Valid values:</p>
         * <ul>
         * <li>0: Normal shutdown.</li>
         * <li>1: Immediate shutdown.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder stopMode(String stopMode) {
            this.putQueryParameter("StopMode", stopMode);
            this.stopMode = stopMode;
            return this;
        }

        @Override
        public SetResellerUserStatusRequest build() {
            return new SetResellerUserStatusRequest(this);
        } 

    } 

}

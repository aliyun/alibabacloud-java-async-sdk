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
 * {@link BindAccountLessLoginUserRequest} extends {@link RequestModel}
 *
 * <p>BindAccountLessLoginUserRequest</p>
 */
public class BindAccountLessLoginUserRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("EndUserId")
    private String endUserId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SerialNumber")
    private String serialNumber;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Uuid")
    private String uuid;

    private BindAccountLessLoginUserRequest(Builder builder) {
        super(builder);
        this.endUserId = builder.endUserId;
        this.serialNumber = builder.serialNumber;
        this.uuid = builder.uuid;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BindAccountLessLoginUserRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return endUserId
     */
    public String getEndUserId() {
        return this.endUserId;
    }

    /**
     * @return serialNumber
     */
    public String getSerialNumber() {
        return this.serialNumber;
    }

    /**
     * @return uuid
     */
    public String getUuid() {
        return this.uuid;
    }

    public static final class Builder extends Request.Builder<BindAccountLessLoginUserRequest, Builder> {
        private String endUserId; 
        private String serialNumber; 
        private String uuid; 

        private Builder() {
            super();
        } 

        private Builder(BindAccountLessLoginUserRequest request) {
            super(request);
            this.endUserId = request.endUserId;
            this.serialNumber = request.serialNumber;
            this.uuid = request.uuid;
        } 

        /**
         * <p>The ID of the user to be bound.</p>
         * 
         * <strong>example:</strong>
         * <p>user-001</p>
         */
        public Builder endUserId(String endUserId) {
            this.putBodyParameter("EndUserId", endUserId);
            this.endUserId = endUserId;
            return this;
        }

        /**
         * <p>The serial number of the hardware terminal to which the passwordless logon user is to be bound.</p>
         * 
         * <strong>example:</strong>
         * <p>ODN49YQCPQYC****</p>
         */
        public Builder serialNumber(String serialNumber) {
            this.putBodyParameter("SerialNumber", serialNumber);
            this.serialNumber = serialNumber;
            return this;
        }

        /**
         * <p>The unique identifier of the terminal to which the passwordless logon user is to be bound.</p>
         * 
         * <strong>example:</strong>
         * <p>04873D3898B51A7DF2455C1E1DC9****</p>
         */
        public Builder uuid(String uuid) {
            this.putBodyParameter("Uuid", uuid);
            this.uuid = uuid;
            return this;
        }

        @Override
        public BindAccountLessLoginUserRequest build() {
            return new BindAccountLessLoginUserRequest(this);
        } 

    } 

}

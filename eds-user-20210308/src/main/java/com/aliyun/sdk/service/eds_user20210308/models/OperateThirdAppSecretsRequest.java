// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eds_user20210308.models;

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
 * {@link OperateThirdAppSecretsRequest} extends {@link RequestModel}
 *
 * <p>OperateThirdAppSecretsRequest</p>
 */
public class OperateThirdAppSecretsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BusinessChannel")
    private String businessChannel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OperateType")
    private String operateType;

    private OperateThirdAppSecretsRequest(Builder builder) {
        super(builder);
        this.businessChannel = builder.businessChannel;
        this.operateType = builder.operateType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static OperateThirdAppSecretsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return businessChannel
     */
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    /**
     * @return operateType
     */
    public String getOperateType() {
        return this.operateType;
    }

    public static final class Builder extends Request.Builder<OperateThirdAppSecretsRequest, Builder> {
        private String businessChannel; 
        private String operateType; 

        private Builder() {
            super();
        } 

        private Builder(OperateThirdAppSecretsRequest request) {
            super(request);
            this.businessChannel = request.businessChannel;
            this.operateType = request.operateType;
        } 

        /**
         * <p>The channel.</p>
         * 
         * <strong>example:</strong>
         * <p>ENTERPRISE</p>
         */
        public Builder businessChannel(String businessChannel) {
            this.putQueryParameter("BusinessChannel", businessChannel);
            this.businessChannel = businessChannel;
            return this;
        }

        /**
         * <p>The type of operation to perform on the third-party application key.</p>
         * 
         * <strong>example:</strong>
         * <p>GENERATE</p>
         */
        public Builder operateType(String operateType) {
            this.putQueryParameter("OperateType", operateType);
            this.operateType = operateType;
            return this;
        }

        @Override
        public OperateThirdAppSecretsRequest build() {
            return new OperateThirdAppSecretsRequest(this);
        } 

    } 

}

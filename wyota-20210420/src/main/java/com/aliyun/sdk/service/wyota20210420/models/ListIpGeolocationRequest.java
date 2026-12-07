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
 * {@link ListIpGeolocationRequest} extends {@link RequestModel}
 *
 * <p>ListIpGeolocationRequest</p>
 */
public class ListIpGeolocationRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ClientType")
    private Integer clientType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("MainBizType")
    private String mainBizType;

    private ListIpGeolocationRequest(Builder builder) {
        super(builder);
        this.clientType = builder.clientType;
        this.mainBizType = builder.mainBizType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListIpGeolocationRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clientType
     */
    public Integer getClientType() {
        return this.clientType;
    }

    /**
     * @return mainBizType
     */
    public String getMainBizType() {
        return this.mainBizType;
    }

    public static final class Builder extends Request.Builder<ListIpGeolocationRequest, Builder> {
        private Integer clientType; 
        private String mainBizType; 

        private Builder() {
            super();
        } 

        private Builder(ListIpGeolocationRequest request) {
            super(request);
            this.clientType = request.clientType;
            this.mainBizType = request.mainBizType;
        } 

        /**
         * <p>The device type. Valid values: 0: Hardware terminal. 1: Software terminal.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder clientType(Integer clientType) {
            this.putBodyParameter("ClientType", clientType);
            this.clientType = clientType;
            return this;
        }

        /**
         * <p>The main business type.</p>
         * 
         * <strong>example:</strong>
         * <p>enterprise</p>
         */
        public Builder mainBizType(String mainBizType) {
            this.putBodyParameter("MainBizType", mainBizType);
            this.mainBizType = mainBizType;
            return this;
        }

        @Override
        public ListIpGeolocationRequest build() {
            return new ListIpGeolocationRequest(this);
        } 

    } 

}

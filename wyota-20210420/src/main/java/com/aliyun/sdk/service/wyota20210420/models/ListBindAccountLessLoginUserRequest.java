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
 * {@link ListBindAccountLessLoginUserRequest} extends {@link RequestModel}
 *
 * <p>ListBindAccountLessLoginUserRequest</p>
 */
public class ListBindAccountLessLoginUserRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ClientType")
    private Integer clientType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("EndUserIds")
    private java.util.List<String> endUserIds;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("MainBizType")
    private String mainBizType;

    private ListBindAccountLessLoginUserRequest(Builder builder) {
        super(builder);
        this.clientType = builder.clientType;
        this.endUserIds = builder.endUserIds;
        this.mainBizType = builder.mainBizType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListBindAccountLessLoginUserRequest create() {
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
     * @return endUserIds
     */
    public java.util.List<String> getEndUserIds() {
        return this.endUserIds;
    }

    /**
     * @return mainBizType
     */
    public String getMainBizType() {
        return this.mainBizType;
    }

    public static final class Builder extends Request.Builder<ListBindAccountLessLoginUserRequest, Builder> {
        private Integer clientType; 
        private java.util.List<String> endUserIds; 
        private String mainBizType; 

        private Builder() {
            super();
        } 

        private Builder(ListBindAccountLessLoginUserRequest request) {
            super(request);
            this.clientType = request.clientType;
            this.endUserIds = request.endUserIds;
            this.mainBizType = request.mainBizType;
        } 

        /**
         * <p>The terminal type. Valid values: 1: Zero client. 2: Soft client.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder clientType(Integer clientType) {
            this.putBodyParameter("ClientType", clientType);
            this.clientType = clientType;
            return this;
        }

        /**
         * <p>The list of user logon identifiers.</p>
         */
        public Builder endUserIds(java.util.List<String> endUserIds) {
            this.putBodyParameter("EndUserIds", endUserIds);
            this.endUserIds = endUserIds;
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
        public ListBindAccountLessLoginUserRequest build() {
            return new ListBindAccountLessLoginUserRequest(this);
        } 

    } 

}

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
 * {@link TransferUserResourcesRequest} extends {@link RequestModel}
 *
 * <p>TransferUserResourcesRequest</p>
 */
public class TransferUserResourcesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BusinessChannel")
    private String businessChannel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SourceUser")
    private String sourceUser;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TargetUser")
    private String targetUser;

    private TransferUserResourcesRequest(Builder builder) {
        super(builder);
        this.businessChannel = builder.businessChannel;
        this.sourceUser = builder.sourceUser;
        this.targetUser = builder.targetUser;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TransferUserResourcesRequest create() {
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
     * @return sourceUser
     */
    public String getSourceUser() {
        return this.sourceUser;
    }

    /**
     * @return targetUser
     */
    public String getTargetUser() {
        return this.targetUser;
    }

    public static final class Builder extends Request.Builder<TransferUserResourcesRequest, Builder> {
        private String businessChannel; 
        private String sourceUser; 
        private String targetUser; 

        private Builder() {
            super();
        } 

        private Builder(TransferUserResourcesRequest request) {
            super(request);
            this.businessChannel = request.businessChannel;
            this.sourceUser = request.sourceUser;
            this.targetUser = request.targetUser;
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
         * <p>The identifier of the user from whom resources are transferred.</p>
         * 
         * <strong>example:</strong>
         * <p>4e7ca1b29d80****</p>
         */
        public Builder sourceUser(String sourceUser) {
            this.putQueryParameter("SourceUser", sourceUser);
            this.sourceUser = sourceUser;
            return this;
        }

        /**
         * <p>The identifier of the user who accepts the resources.</p>
         * 
         * <strong>example:</strong>
         * <p>4e7ca1b29d80****i2r</p>
         */
        public Builder targetUser(String targetUser) {
            this.putQueryParameter("TargetUser", targetUser);
            this.targetUser = targetUser;
            return this;
        }

        @Override
        public TransferUserResourcesRequest build() {
            return new TransferUserResourcesRequest(this);
        } 

    } 

}

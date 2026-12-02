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
 * {@link DeleteCustomResourceRequest} extends {@link RequestModel}
 *
 * <p>DeleteCustomResourceRequest</p>
 */
public class DeleteCustomResourceRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("CustomResourceId")
    private String customResourceId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("MainBizType")
    private String mainBizType;

    private DeleteCustomResourceRequest(Builder builder) {
        super(builder);
        this.customResourceId = builder.customResourceId;
        this.mainBizType = builder.mainBizType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DeleteCustomResourceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return customResourceId
     */
    public String getCustomResourceId() {
        return this.customResourceId;
    }

    /**
     * @return mainBizType
     */
    public String getMainBizType() {
        return this.mainBizType;
    }

    public static final class Builder extends Request.Builder<DeleteCustomResourceRequest, Builder> {
        private String customResourceId; 
        private String mainBizType; 

        private Builder() {
            super();
        } 

        private Builder(DeleteCustomResourceRequest request) {
            super(request);
            this.customResourceId = request.customResourceId;
            this.mainBizType = request.mainBizType;
        } 

        /**
         * <p>The ID of the custom resource task to delete.</p>
         * 
         * <strong>example:</strong>
         * <p>cr-***</p>
         */
        public Builder customResourceId(String customResourceId) {
            this.putBodyParameter("CustomResourceId", customResourceId);
            this.customResourceId = customResourceId;
            return this;
        }

        /**
         * <p>The business type to which the custom resource belongs.</p>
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
        public DeleteCustomResourceRequest build() {
            return new DeleteCustomResourceRequest(this);
        } 

    } 

}

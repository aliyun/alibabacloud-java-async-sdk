// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link RemoveMyFocusResourceRequest} extends {@link RequestModel}
 *
 * <p>RemoveMyFocusResourceRequest</p>
 */
public class RemoveMyFocusResourceRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("resName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String resName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("resType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String resType;

    private RemoveMyFocusResourceRequest(Builder builder) {
        super(builder);
        this.resName = builder.resName;
        this.resType = builder.resType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RemoveMyFocusResourceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return resName
     */
    public String getResName() {
        return this.resName;
    }

    /**
     * @return resType
     */
    public String getResType() {
        return this.resType;
    }

    public static final class Builder extends Request.Builder<RemoveMyFocusResourceRequest, Builder> {
        private String resName; 
        private String resType; 

        private Builder() {
            super();
        } 

        private Builder(RemoveMyFocusResourceRequest request) {
            super(request);
            this.resName = request.resName;
            this.resType = request.resType;
        } 

        /**
         * <p>The name of the project or quota to unwatch.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example_project</p>
         */
        public Builder resName(String resName) {
            this.putQueryParameter("resName", resName);
            this.resName = resName;
            return this;
        }

        /**
         * <p>The type of the resource to unwatch. Use PROJECT for projects.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>PROJECT</p>
         */
        public Builder resType(String resType) {
            this.putQueryParameter("resType", resType);
            this.resType = resType;
            return this;
        }

        @Override
        public RemoveMyFocusResourceRequest build() {
            return new RemoveMyFocusResourceRequest(this);
        } 

    } 

}

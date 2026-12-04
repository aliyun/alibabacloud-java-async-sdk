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
 * {@link AddMyFocusResourceRequest} extends {@link RequestModel}
 *
 * <p>AddMyFocusResourceRequest</p>
 */
public class AddMyFocusResourceRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("resExt")
    private String resExt;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("resName")
    private String resName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("resType")
    private String resType;

    private AddMyFocusResourceRequest(Builder builder) {
        super(builder);
        this.resExt = builder.resExt;
        this.resName = builder.resName;
        this.resType = builder.resType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AddMyFocusResourceRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return resExt
     */
    public String getResExt() {
        return this.resExt;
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

    public static final class Builder extends Request.Builder<AddMyFocusResourceRequest, Builder> {
        private String resExt; 
        private String resName; 
        private String resType; 

        private Builder() {
            super();
        } 

        private Builder(AddMyFocusResourceRequest request) {
            super(request);
            this.resExt = request.resExt;
            this.resName = request.resName;
            this.resType = request.resType;
        } 

        /**
         * <p>The optional extended information saved with the focus entry. The console saves the region where the resource is located as a JSON string.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;regionId&quot;:&quot;cn-hangzhou&quot;}</p>
         */
        public Builder resExt(String resExt) {
            this.putBodyParameter("resExt", resExt);
            this.resExt = resExt;
            return this;
        }

        /**
         * <p>The name of the resource to focus on. Use the project name for projects and the quota name for quotas.</p>
         * 
         * <strong>example:</strong>
         * <p>example_project</p>
         */
        public Builder resName(String resName) {
            this.putBodyParameter("resName", resName);
            this.resName = resName;
            return this;
        }

        /**
         * <p>The type of the resource to focus on. Use PROJECT for projects.</p>
         * 
         * <strong>example:</strong>
         * <p>PROJECT</p>
         */
        public Builder resType(String resType) {
            this.putBodyParameter("resType", resType);
            this.resType = resType;
            return this;
        }

        @Override
        public AddMyFocusResourceRequest build() {
            return new AddMyFocusResourceRequest(this);
        } 

    } 

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.aidge20260428.models;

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
 * {@link VacancyDetectionSyncRequest} extends {@link RequestModel}
 *
 * <p>VacancyDetectionSyncRequest</p>
 */
public class VacancyDetectionSyncRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Image")
    @com.aliyun.core.annotation.Validation(required = true)
    private String image;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Type")
    @com.aliyun.core.annotation.Validation(required = true)
    private String type;

    private VacancyDetectionSyncRequest(Builder builder) {
        super(builder);
        this.image = builder.image;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static VacancyDetectionSyncRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return image
     */
    public String getImage() {
        return this.image;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder extends Request.Builder<VacancyDetectionSyncRequest, Builder> {
        private String image; 
        private String type; 

        private Builder() {
            super();
        } 

        private Builder(VacancyDetectionSyncRequest request) {
            super(request);
            this.image = request.image;
            this.type = request.type;
        } 

        /**
         * <p>The image to be detected. Only HTTPS image URLs that are publicly accessible are supported.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://img.alicdn.com/shelf.jpg">https://img.alicdn.com/shelf.jpg</a></p>
         */
        public Builder image(String image) {
            this.putBodyParameter("Image", image);
            this.image = image;
            return this;
        }

        /**
         * <p>The image input type.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>url</p>
         */
        public Builder type(String type) {
            this.putBodyParameter("Type", type);
            this.type = type;
            return this;
        }

        @Override
        public VacancyDetectionSyncRequest build() {
            return new VacancyDetectionSyncRequest(this);
        } 

    } 

}

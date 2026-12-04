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
 * {@link RemoveImageRequest} extends {@link RequestModel}
 *
 * <p>RemoveImageRequest</p>
 */
public class RemoveImageRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    private RemoveImageRequest(Builder builder) {
        super(builder);
        this.name = builder.name;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static RemoveImageRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    public static final class Builder extends Request.Builder<RemoveImageRequest, Builder> {
        private String name; 

        private Builder() {
            super();
        } 

        private Builder(RemoveImageRequest request) {
            super(request);
            this.name = request.name;
        } 

        /**
         * <p>The name of the image.</p>
         * 
         * <strong>example:</strong>
         * <p>example_python_image</p>
         */
        public Builder name(String name) {
            this.putPathParameter("name", name);
            this.name = name;
            return this;
        }

        @Override
        public RemoveImageRequest build() {
            return new RemoveImageRequest(this);
        } 

    } 

}

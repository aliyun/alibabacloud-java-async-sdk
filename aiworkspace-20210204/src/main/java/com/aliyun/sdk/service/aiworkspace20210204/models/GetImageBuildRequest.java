// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.aiworkspace20210204.models;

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
 * {@link GetImageBuildRequest} extends {@link RequestModel}
 *
 * <p>GetImageBuildRequest</p>
 */
public class GetImageBuildRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("ImageBuildId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String imageBuildId;

    private GetImageBuildRequest(Builder builder) {
        super(builder);
        this.imageBuildId = builder.imageBuildId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetImageBuildRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return imageBuildId
     */
    public String getImageBuildId() {
        return this.imageBuildId;
    }

    public static final class Builder extends Request.Builder<GetImageBuildRequest, Builder> {
        private String imageBuildId; 

        private Builder() {
            super();
        } 

        private Builder(GetImageBuildRequest request) {
            super(request);
            this.imageBuildId = request.imageBuildId;
        } 

        /**
         * <p>The image build ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>build-****abcd</p>
         */
        public Builder imageBuildId(String imageBuildId) {
            this.putPathParameter("ImageBuildId", imageBuildId);
            this.imageBuildId = imageBuildId;
            return this;
        }

        @Override
        public GetImageBuildRequest build() {
            return new GetImageBuildRequest(this);
        } 

    } 

}

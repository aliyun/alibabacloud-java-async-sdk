// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link GetArtifactRequest} extends {@link RequestModel}
 *
 * <p>GetArtifactRequest</p>
 */
public class GetArtifactRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("artifactPath")
    @com.aliyun.core.annotation.Validation(required = true)
    private String artifactPath;

    private GetArtifactRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.name = builder.name;
        this.artifactPath = builder.artifactPath;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetArtifactRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return artifactPath
     */
    public String getArtifactPath() {
        return this.artifactPath;
    }

    public static final class Builder extends Request.Builder<GetArtifactRequest, Builder> {
        private String regionId; 
        private String name; 
        private String artifactPath; 

        private Builder() {
            super();
        } 

        private Builder(GetArtifactRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.name = request.name;
            this.artifactPath = request.artifactPath;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The name of the digital worker to which the artifact belongs. The name must start with a lowercase letter or a digit and can contain only lowercase letters, digits, underscores, and hyphens.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>test-de-01</p>
         */
        public Builder name(String name) {
            this.putPathParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The path of the artifact file to download relative to the root directory of the digital worker files, including the file name. Use a forward slash (/) to separate multiple directory levels. The path cannot start with a forward slash (/) or contain two consecutive periods (..).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>reports/a.txt</p>
         */
        public Builder artifactPath(String artifactPath) {
            this.putQueryParameter("artifactPath", artifactPath);
            this.artifactPath = artifactPath;
            return this;
        }

        @Override
        public GetArtifactRequest build() {
            return new GetArtifactRequest(this);
        } 

    } 

}

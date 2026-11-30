// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ice20201109.models;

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
 * {@link CreateSearchLibRequest} extends {@link RequestModel}
 *
 * <p>CreateSearchLibRequest</p>
 */
public class CreateSearchLibRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SearchLibConfig")
    private String searchLibConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SearchLibName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String searchLibName;

    private CreateSearchLibRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.searchLibConfig = builder.searchLibConfig;
        this.searchLibName = builder.searchLibName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateSearchLibRequest create() {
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
     * @return searchLibConfig
     */
    public String getSearchLibConfig() {
        return this.searchLibConfig;
    }

    /**
     * @return searchLibName
     */
    public String getSearchLibName() {
        return this.searchLibName;
    }

    public static final class Builder extends Request.Builder<CreateSearchLibRequest, Builder> {
        private String regionId; 
        private String searchLibConfig; 
        private String searchLibName; 

        private Builder() {
            super();
        } 

        private Builder(CreateSearchLibRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.searchLibConfig = request.searchLibConfig;
            this.searchLibName = request.searchLibName;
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
         * <p>The configuration of the search library. The value is a JSON string that contains the following field:</p>
         * <ul>
         * <li>faceGroupIds: the IDs of self-registered face libraries. The face libraries are created by calling CreateRecognitionLib. You can specify up to three self-registered face libraries. Separate multiple IDs with commas (,).</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{&quot;faceGroupIds&quot;:&quot;xxx1,xxx2,xx3&quot;}</p>
         */
        public Builder searchLibConfig(String searchLibConfig) {
            this.putQueryParameter("SearchLibConfig", searchLibConfig);
            this.searchLibConfig = searchLibConfig;
            return this;
        }

        /**
         * <p>The name of the search library. It must be a combination of digits and letters. For IP camera (IPC) scenarios, the prefix must be &quot;IPCamera_&quot;. For other scenarios, you can customize the name.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>test1</p>
         */
        public Builder searchLibName(String searchLibName) {
            this.putQueryParameter("SearchLibName", searchLibName);
            this.searchLibName = searchLibName;
            return this;
        }

        @Override
        public CreateSearchLibRequest build() {
            return new CreateSearchLibRequest(this);
        } 

    } 

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.yike20260707.models;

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
 * {@link GetStoryboardRequest} extends {@link RequestModel}
 *
 * <p>GetStoryboardRequest</p>
 */
public class GetStoryboardRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StoryboardId")
    private String storyboardId;

    private GetStoryboardRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.storyboardId = builder.storyboardId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetStoryboardRequest create() {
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
     * @return storyboardId
     */
    public String getStoryboardId() {
        return this.storyboardId;
    }

    public static final class Builder extends Request.Builder<GetStoryboardRequest, Builder> {
        private String regionId; 
        private String storyboardId; 

        private Builder() {
            super();
        } 

        private Builder(GetStoryboardRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.storyboardId = request.storyboardId;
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
         * <p>The ID of the storyboard. This ID is returned by the CreateStoryboard operation and serves as the unique identifier for the storyboard.</p>
         * 
         * <strong>example:</strong>
         * <p>xxx134xxx</p>
         */
        public Builder storyboardId(String storyboardId) {
            this.putQueryParameter("StoryboardId", storyboardId);
            this.storyboardId = storyboardId;
            return this;
        }

        @Override
        public GetStoryboardRequest build() {
            return new GetStoryboardRequest(this);
        } 

    } 

}

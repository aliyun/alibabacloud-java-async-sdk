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
 * {@link CreateStoryboardResponseBody} extends {@link TeaModel}
 *
 * <p>CreateStoryboardResponseBody</p>
 */
public class CreateStoryboardResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("StoryboardId")
    private String storyboardId;

    private CreateStoryboardResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.storyboardId = builder.storyboardId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateStoryboardResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return storyboardId
     */
    public String getStoryboardId() {
        return this.storyboardId;
    }

    public static final class Builder {
        private String requestId; 
        private String storyboardId; 

        private Builder() {
        } 

        private Builder(CreateStoryboardResponseBody model) {
            this.requestId = model.requestId;
            this.storyboardId = model.storyboardId;
        } 

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p><strong><strong><strong>11-DB8D-4A9A-875B-275798</strong></strong></strong></p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The storyboard ID.</p>
         * 
         * <strong>example:</strong>
         * <p>xxx134xxx</p>
         */
        public Builder storyboardId(String storyboardId) {
            this.storyboardId = storyboardId;
            return this;
        }

        public CreateStoryboardResponseBody build() {
            return new CreateStoryboardResponseBody(this);
        } 

    } 

}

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
 * {@link GetStoryboardResponseBody} extends {@link TeaModel}
 *
 * <p>GetStoryboardResponseBody</p>
 */
public class GetStoryboardResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Storyboard")
    private String storyboard;

    private GetStoryboardResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.storyboard = builder.storyboard;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetStoryboardResponseBody create() {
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
     * @return storyboard
     */
    public String getStoryboard() {
        return this.storyboard;
    }

    public static final class Builder {
        private String requestId; 
        private String storyboard; 

        private Builder() {
        } 

        private Builder(GetStoryboardResponseBody model) {
            this.requestId = model.requestId;
            this.storyboard = model.storyboard;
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
         * <p>The complete JSON of the storyboard.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;xxx&quot;:&quot;xxx&quot;}</p>
         */
        public Builder storyboard(String storyboard) {
            this.storyboard = storyboard;
            return this;
        }

        public GetStoryboardResponseBody build() {
            return new GetStoryboardResponseBody(this);
        } 

    } 

}

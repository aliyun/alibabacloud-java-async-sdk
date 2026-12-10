// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.appstream_center20210901.models;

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
 * {@link CreateBrowserInstanceGroupResponseBody} extends {@link TeaModel}
 *
 * <p>CreateBrowserInstanceGroupResponseBody</p>
 */
public class CreateBrowserInstanceGroupResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("BrowserInstanceGroupModel")
    private BrowserInstanceGroupModel browserInstanceGroupModel;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private CreateBrowserInstanceGroupResponseBody(Builder builder) {
        this.browserInstanceGroupModel = builder.browserInstanceGroupModel;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateBrowserInstanceGroupResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return browserInstanceGroupModel
     */
    public BrowserInstanceGroupModel getBrowserInstanceGroupModel() {
        return this.browserInstanceGroupModel;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private BrowserInstanceGroupModel browserInstanceGroupModel; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(CreateBrowserInstanceGroupResponseBody model) {
            this.browserInstanceGroupModel = model.browserInstanceGroupModel;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The creation result of the cloud browser group, including the resource ID and order ID.</p>
         */
        public Builder browserInstanceGroupModel(BrowserInstanceGroupModel browserInstanceGroupModel) {
            this.browserInstanceGroupModel = browserInstanceGroupModel;
            return this;
        }

        /**
         * <p>The unique ID of the request, which can be used for troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>1CBAFFAB-B697-4049-A9B1-67E1FC5F****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public CreateBrowserInstanceGroupResponseBody build() {
            return new CreateBrowserInstanceGroupResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link CreateBrowserInstanceGroupResponseBody} extends {@link TeaModel}
     *
     * <p>CreateBrowserInstanceGroupResponseBody</p>
     */
    public static class BrowserInstanceGroupModel extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BrowserInstanceGroupId")
        private String browserInstanceGroupId;

        @com.aliyun.core.annotation.NameInMap("OrderId")
        private String orderId;

        private BrowserInstanceGroupModel(Builder builder) {
            this.browserInstanceGroupId = builder.browserInstanceGroupId;
            this.orderId = builder.orderId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static BrowserInstanceGroupModel create() {
            return builder().build();
        }

        /**
         * @return browserInstanceGroupId
         */
        public String getBrowserInstanceGroupId() {
            return this.browserInstanceGroupId;
        }

        /**
         * @return orderId
         */
        public String getOrderId() {
            return this.orderId;
        }

        public static final class Builder {
            private String browserInstanceGroupId; 
            private String orderId; 

            private Builder() {
            } 

            private Builder(BrowserInstanceGroupModel model) {
                this.browserInstanceGroupId = model.browserInstanceGroupId;
                this.orderId = model.orderId;
            } 

            /**
             * <p>The ID of the newly created cloud browser group. The return of this ID does not indicate that the resource is ready.</p>
             * 
             * <strong>example:</strong>
             * <p>big-0bz55ixxxxx9xi9w9</p>
             */
            public Builder browserInstanceGroupId(String browserInstanceGroupId) {
                this.browserInstanceGroupId = browserInstanceGroupId;
                return this;
            }

            /**
             * <p>The ID of the order generated for this creation.</p>
             * 
             * <strong>example:</strong>
             * <p>12345****</p>
             */
            public Builder orderId(String orderId) {
                this.orderId = orderId;
                return this;
            }

            public BrowserInstanceGroupModel build() {
                return new BrowserInstanceGroupModel(this);
            } 

        } 

    }
}

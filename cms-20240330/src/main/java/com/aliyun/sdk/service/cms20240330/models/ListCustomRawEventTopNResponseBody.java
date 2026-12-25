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
 * {@link ListCustomRawEventTopNResponseBody} extends {@link TeaModel}
 *
 * <p>ListCustomRawEventTopNResponseBody</p>
 */
public class ListCustomRawEventTopNResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("eventList")
    private java.util.List<String> eventList;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private ListCustomRawEventTopNResponseBody(Builder builder) {
        this.eventList = builder.eventList;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListCustomRawEventTopNResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return eventList
     */
    public java.util.List<String> getEventList() {
        return this.eventList;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private java.util.List<String> eventList; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ListCustomRawEventTopNResponseBody model) {
            this.eventList = model.eventList;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The list of the most recent raw events reported for the custom event integration, sorted by receive time in descending order.</p>
         */
        public Builder eventList(java.util.List<String> eventList) {
            this.eventList = eventList;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>cms_1234567890ab4cde8f0123456789abcd</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ListCustomRawEventTopNResponseBody build() {
            return new ListCustomRawEventTopNResponseBody(this);
        } 

    } 

}

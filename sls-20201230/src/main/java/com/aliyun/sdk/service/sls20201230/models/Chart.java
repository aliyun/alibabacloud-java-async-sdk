// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link Chart} extends {@link TeaModel}
 *
 * <p>Chart</p>
 */
public class Chart extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("action")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.Map<String, ?> action;

    @com.aliyun.core.annotation.NameInMap("display")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.Map<String, ?> display;

    @com.aliyun.core.annotation.NameInMap("search")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.Map<String, ?> search;

    @com.aliyun.core.annotation.NameInMap("title")
    @com.aliyun.core.annotation.Validation(required = true)
    private String title;

    @com.aliyun.core.annotation.NameInMap("type")
    @com.aliyun.core.annotation.Validation(required = true)
    private String type;

    private Chart(Builder builder) {
        this.action = builder.action;
        this.display = builder.display;
        this.search = builder.search;
        this.title = builder.title;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Chart create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return action
     */
    public java.util.Map<String, ?> getAction() {
        return this.action;
    }

    /**
     * @return display
     */
    public java.util.Map<String, ?> getDisplay() {
        return this.display;
    }

    /**
     * @return search
     */
    public java.util.Map<String, ?> getSearch() {
        return this.search;
    }

    /**
     * @return title
     */
    public String getTitle() {
        return this.title;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder {
        private java.util.Map<String, ?> action; 
        private java.util.Map<String, ?> display; 
        private java.util.Map<String, ?> search; 
        private String title; 
        private String type; 

        private Builder() {
        } 

        private Builder(Chart model) {
            this.action = model.action;
            this.display = model.display;
            this.search = model.search;
            this.title = model.title;
            this.type = model.type;
        } 

        /**
         * <p>action</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;type&quot;: &quot;drilldown&quot;,
         *   &quot;openLogstore&quot;: {
         *     &quot;logstore&quot;: &quot;nginx-access-log&quot;,
         *     &quot;query&quot;: &quot;status: 500&quot;
         *   }
         * }</p>
         */
        public Builder action(java.util.Map<String, ?> action) {
            this.action = action;
            return this;
        }

        /**
         * <p>The chart display configuration.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;xAxis&quot;: [&quot;time&quot;],
         *   &quot;yAxis&quot;: [&quot;count&quot;],
         *   &quot;xPos&quot;: 0,
         *   &quot;yPos&quot;: 0,
         *   &quot;width&quot;: 10,
         *   &quot;height&quot;: 8,
         *   &quot;showTitle&quot;: true,
         *   &quot;showLegend&quot;: true,
         *   &quot;legendPosition&quot;: &quot;bottom&quot;,
         *   &quot;lineWidth&quot;: 2,
         *   &quot;showPoint&quot;: true,
         *   &quot;fillArea&quot;: false
         * }</p>
         */
        public Builder display(java.util.Map<String, ?> display) {
            this.display = display;
            return this;
        }

        /**
         * <p>The query configuration.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;logstore&quot;: &quot;nginx-access-log&quot;,
         *   &quot;query&quot;: &quot;(*)| SELECT date_format(<strong>time</strong> - <strong>time</strong> % 60, &quot;%H:%i:%s&quot;) as time, count(1) as count GROUP BY time ORDER BY time&quot;,
         *   &quot;timeSpanType&quot;: &quot;Relative&quot;,
         *   &quot;start&quot;: &quot;-1h&quot;,
         *   &quot;end&quot;: &quot;now&quot;
         * }</p>
         */
        public Builder search(java.util.Map<String, ?> search) {
            this.search = search;
            return this;
        }

        /**
         * <p>The chart title.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>my-chart</p>
         */
        public Builder title(String title) {
            this.title = title;
            return this;
        }

        /**
         * <p>The chart type.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>linepro</p>
         */
        public Builder type(String type) {
            this.type = type;
            return this;
        }

        public Chart build() {
            return new Chart(this);
        } 

    } 

}

// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ada20260701.models;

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
 * {@link ListDashboardVersionsResponseBody} extends {@link TeaModel}
 *
 * <p>ListDashboardVersionsResponseBody</p>
 */
public class ListDashboardVersionsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Versions")
    private java.util.List<Versions> versions;

    private ListDashboardVersionsResponseBody(Builder builder) {
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.versions = builder.versions;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListDashboardVersionsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return versions
     */
    public java.util.List<Versions> getVersions() {
        return this.versions;
    }

    public static final class Builder {
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 
        private java.util.List<Versions> versions; 

        private Builder() {
        } 

        private Builder(ListDashboardVersionsResponseBody model) {
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.versions = model.versions;
        } 

        /**
         * <p>The actual maximum number of results per page that takes effect in this query.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token required to query the next page. If the last page is reached, this field is empty or not returned.</p>
         * 
         * <strong>example:</strong>
         * <p>eyJrIjoidmVyc2lvbnMifQ.0123456789abcdef012345</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The unique identity of the request, used for Tracing Analysis and troubleshooting.</p>
         * 
         * <strong>example:</strong>
         * <p>0A1B2C3D-4E5F-6789-ABCD-EF0123456789</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The list of historical version summaries for the dashboard, sorted in descending order of version number.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;Version&quot;:&quot;2&quot;,&quot;GmtCreate&quot;:1795140300000,&quot;CommitMessage&quot;:&quot;Adjust chart layout&quot;,&quot;ChangeOrigin&quot;:&quot;MANUAL&quot;},{&quot;Version&quot;:&quot;1&quot;,&quot;GmtCreate&quot;:1795140000000,&quot;CommitMessage&quot;:&quot;Initialize revenue overview dashboard&quot;,&quot;ChangeOrigin&quot;:&quot;AI&quot;}]</p>
         */
        public Builder versions(java.util.List<Versions> versions) {
            this.versions = versions;
            return this;
        }

        public ListDashboardVersionsResponseBody build() {
            return new ListDashboardVersionsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListDashboardVersionsResponseBody} extends {@link TeaModel}
     *
     * <p>ListDashboardVersionsResponseBody</p>
     */
    public static class Versions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ChangeOrigin")
        private String changeOrigin;

        @com.aliyun.core.annotation.NameInMap("CommitMessage")
        private String commitMessage;

        @com.aliyun.core.annotation.NameInMap("GmtCreate")
        private Long gmtCreate;

        @com.aliyun.core.annotation.NameInMap("RestoredFromVersion")
        private String restoredFromVersion;

        @com.aliyun.core.annotation.NameInMap("Version")
        private String version;

        private Versions(Builder builder) {
            this.changeOrigin = builder.changeOrigin;
            this.commitMessage = builder.commitMessage;
            this.gmtCreate = builder.gmtCreate;
            this.restoredFromVersion = builder.restoredFromVersion;
            this.version = builder.version;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Versions create() {
            return builder().build();
        }

        /**
         * @return changeOrigin
         */
        public String getChangeOrigin() {
            return this.changeOrigin;
        }

        /**
         * @return commitMessage
         */
        public String getCommitMessage() {
            return this.commitMessage;
        }

        /**
         * @return gmtCreate
         */
        public Long getGmtCreate() {
            return this.gmtCreate;
        }

        /**
         * @return restoredFromVersion
         */
        public String getRestoredFromVersion() {
            return this.restoredFromVersion;
        }

        /**
         * @return version
         */
        public String getVersion() {
            return this.version;
        }

        public static final class Builder {
            private String changeOrigin; 
            private String commitMessage; 
            private Long gmtCreate; 
            private String restoredFromVersion; 
            private String version; 

            private Builder() {
            } 

            private Builder(Versions model) {
                this.changeOrigin = model.changeOrigin;
                this.commitMessage = model.commitMessage;
                this.gmtCreate = model.gmtCreate;
                this.restoredFromVersion = model.restoredFromVersion;
                this.version = model.version;
            } 

            /**
             * <p>The source of the version change. Valid values: <code>AI</code> and <code>MANUAL</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>MANUAL</p>
             */
            public Builder changeOrigin(String changeOrigin) {
                this.changeOrigin = changeOrigin;
                return this;
            }

            /**
             * <p>The commit message entered when saving this version. If no message was entered, this field is empty or not returned.</p>
             * 
             * <strong>example:</strong>
             * <p>Update revenue trend chart layout</p>
             */
            public Builder commitMessage(String commitMessage) {
                this.commitMessage = commitMessage;
                return this;
            }

            /**
             * <p>The time when the version was created. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1795140300000</p>
             */
            public Builder gmtCreate(Long gmtCreate) {
                this.gmtCreate = gmtCreate;
                return this;
            }

            /**
             * <p>The source version number from which this version was restored, if it was generated by restoring a historical version. Otherwise, this field is empty or not returned.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder restoredFromVersion(String restoredFromVersion) {
                this.restoredFromVersion = restoredFromVersion;
                return this;
            }

            /**
             * <p>The version number of the dashboard, which monotonically increases starting from 1.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder version(String version) {
                this.version = version;
                return this;
            }

            public Versions build() {
                return new Versions(this);
            } 

        } 

    }
}

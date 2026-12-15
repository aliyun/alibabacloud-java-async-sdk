// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dtsai20260401.models;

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
 * {@link WebSearchResponseBody} extends {@link TeaModel}
 *
 * <p>WebSearchResponseBody</p>
 */
public class WebSearchResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ErrorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("ErrorMessage")
    private String errorMessage;

    @com.aliyun.core.annotation.NameInMap("HttpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("Query")
    private String query;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SearchPageScreenshots")
    private java.util.List<SearchPageScreenshots> searchPageScreenshots;

    @com.aliyun.core.annotation.NameInMap("SearchResult")
    private java.util.List<SearchResult> searchResult;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("TotalResults")
    private Integer totalResults;

    private WebSearchResponseBody(Builder builder) {
        this.errorCode = builder.errorCode;
        this.errorMessage = builder.errorMessage;
        this.httpStatusCode = builder.httpStatusCode;
        this.query = builder.query;
        this.requestId = builder.requestId;
        this.searchPageScreenshots = builder.searchPageScreenshots;
        this.searchResult = builder.searchResult;
        this.success = builder.success;
        this.totalResults = builder.totalResults;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static WebSearchResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return errorCode
     */
    public String getErrorCode() {
        return this.errorCode;
    }

    /**
     * @return errorMessage
     */
    public String getErrorMessage() {
        return this.errorMessage;
    }

    /**
     * @return httpStatusCode
     */
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
    }

    /**
     * @return query
     */
    public String getQuery() {
        return this.query;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return searchPageScreenshots
     */
    public java.util.List<SearchPageScreenshots> getSearchPageScreenshots() {
        return this.searchPageScreenshots;
    }

    /**
     * @return searchResult
     */
    public java.util.List<SearchResult> getSearchResult() {
        return this.searchResult;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    /**
     * @return totalResults
     */
    public Integer getTotalResults() {
        return this.totalResults;
    }

    public static final class Builder {
        private String errorCode; 
        private String errorMessage; 
        private Integer httpStatusCode; 
        private String query; 
        private String requestId; 
        private java.util.List<SearchPageScreenshots> searchPageScreenshots; 
        private java.util.List<SearchResult> searchResult; 
        private Boolean success; 
        private Integer totalResults; 

        private Builder() {
        } 

        private Builder(WebSearchResponseBody model) {
            this.errorCode = model.errorCode;
            this.errorMessage = model.errorMessage;
            this.httpStatusCode = model.httpStatusCode;
            this.query = model.query;
            this.requestId = model.requestId;
            this.searchPageScreenshots = model.searchPageScreenshots;
            this.searchResult = model.searchResult;
            this.success = model.success;
            this.totalResults = model.totalResults;
        } 

        /**
         * <p>The error code.</p>
         * 
         * <strong>example:</strong>
         * <p>ErrorMessage Code</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>ErrorMessage Example</p>
         */
        public Builder errorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }

        /**
         * <p>The HTTP status code.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The search query statement returned when the synchronous search is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>Spring Boot</p>
         */
        public Builder query(String query) {
            this.query = query;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>A30D0930-xxxx-xxxx-xxxx-C2C661CC8B58</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The list of screenshots of the search engine result pages returned when the synchronous search is successful and IncludeScreenshot is set to true. An empty array is returned if no screenshots are available.</p>
         */
        public Builder searchPageScreenshots(java.util.List<SearchPageScreenshots> searchPageScreenshots) {
            this.searchPageScreenshots = searchPageScreenshots;
            return this;
        }

        /**
         * <p>The list of results returned when the synchronous search is successful.</p>
         */
        public Builder searchResult(java.util.List<SearchResult> searchResult) {
            this.searchResult = searchResult;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        /**
         * <p>The total number of actual results returned when the synchronous search is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder totalResults(Integer totalResults) {
            this.totalResults = totalResults;
            return this;
        }

        public WebSearchResponseBody build() {
            return new WebSearchResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link WebSearchResponseBody} extends {@link TeaModel}
     *
     * <p>WebSearchResponseBody</p>
     */
    public static class SearchPageScreenshots extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DataBase64")
        private String dataBase64;

        @com.aliyun.core.annotation.NameInMap("Error")
        private String error;

        @com.aliyun.core.annotation.NameInMap("MimeType")
        private String mimeType;

        @com.aliyun.core.annotation.NameInMap("PageOffset")
        private Integer pageOffset;

        @com.aliyun.core.annotation.NameInMap("PageUrl")
        private String pageUrl;

        @com.aliyun.core.annotation.NameInMap("ResultUrls")
        private java.util.List<String> resultUrls;

        @com.aliyun.core.annotation.NameInMap("SearchEngine")
        private String searchEngine;

        private SearchPageScreenshots(Builder builder) {
            this.dataBase64 = builder.dataBase64;
            this.error = builder.error;
            this.mimeType = builder.mimeType;
            this.pageOffset = builder.pageOffset;
            this.pageUrl = builder.pageUrl;
            this.resultUrls = builder.resultUrls;
            this.searchEngine = builder.searchEngine;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SearchPageScreenshots create() {
            return builder().build();
        }

        /**
         * @return dataBase64
         */
        public String getDataBase64() {
            return this.dataBase64;
        }

        /**
         * @return error
         */
        public String getError() {
            return this.error;
        }

        /**
         * @return mimeType
         */
        public String getMimeType() {
            return this.mimeType;
        }

        /**
         * @return pageOffset
         */
        public Integer getPageOffset() {
            return this.pageOffset;
        }

        /**
         * @return pageUrl
         */
        public String getPageUrl() {
            return this.pageUrl;
        }

        /**
         * @return resultUrls
         */
        public java.util.List<String> getResultUrls() {
            return this.resultUrls;
        }

        /**
         * @return searchEngine
         */
        public String getSearchEngine() {
            return this.searchEngine;
        }

        public static final class Builder {
            private String dataBase64; 
            private String error; 
            private String mimeType; 
            private Integer pageOffset; 
            private String pageUrl; 
            private java.util.List<String> resultUrls; 
            private String searchEngine; 

            private Builder() {
            } 

            private Builder(SearchPageScreenshots model) {
                this.dataBase64 = model.dataBase64;
                this.error = model.error;
                this.mimeType = model.mimeType;
                this.pageOffset = model.pageOffset;
                this.pageUrl = model.pageUrl;
                this.resultUrls = model.resultUrls;
                this.searchEngine = model.searchEngine;
            } 

            /**
             * <p>The Base64 encoding of the original screenshot bytes.</p>
             * 
             * <strong>example:</strong>
             * <p>iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAQAAAC1HAwCAAAAC0lEQVR42mP8/x8AAwMCAO+jZ1sAAAAASUVORK5CYII=</p>
             */
            public Builder dataBase64(String dataBase64) {
                this.dataBase64 = dataBase64;
                return this;
            }

            /**
             * <p>The error message returned when the screenshot generation for the page fails.</p>
             * 
             * <strong>example:</strong>
             * <p>TargetClosedError</p>
             */
            public Builder error(String error) {
                this.error = error;
                return this;
            }

            /**
             * <p>The media type of the screenshot data, such as image/jpeg.</p>
             * 
             * <strong>example:</strong>
             * <p>image/png</p>
             */
            public Builder mimeType(String mimeType) {
                this.mimeType = mimeType;
                return this;
            }

            /**
             * <p>The starting offset of the search engine result page, starting from 0.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder pageOffset(Integer pageOffset) {
                this.pageOffset = pageOffset;
                return this;
            }

            /**
             * <p>The URL of the search engine result page for which the screenshot is generated.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://www.baidu.com/s?wd=DTS">https://www.baidu.com/s?wd=DTS</a></p>
             */
            public Builder pageUrl(String pageUrl) {
                this.pageUrl = pageUrl;
                return this;
            }

            /**
             * <p>The list of result URLs on the search result page.</p>
             */
            public Builder resultUrls(java.util.List<String> resultUrls) {
                this.resultUrls = resultUrls;
                return this;
            }

            /**
             * <p>The search engine that generated the result page screenshot.</p>
             * 
             * <strong>example:</strong>
             * <p>baidu</p>
             */
            public Builder searchEngine(String searchEngine) {
                this.searchEngine = searchEngine;
                return this;
            }

            public SearchPageScreenshots build() {
                return new SearchPageScreenshots(this);
            } 

        } 

    }
    /**
     * 
     * {@link WebSearchResponseBody} extends {@link TeaModel}
     *
     * <p>WebSearchResponseBody</p>
     */
    public static class SearchResult extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("OriginalUrl")
        private String originalUrl;

        @com.aliyun.core.annotation.NameInMap("SearchEngine")
        private String searchEngine;

        @com.aliyun.core.annotation.NameInMap("SearchEngineUrl")
        private String searchEngineUrl;

        @com.aliyun.core.annotation.NameInMap("Snippet")
        private String snippet;

        @com.aliyun.core.annotation.NameInMap("Title")
        private String title;

        @com.aliyun.core.annotation.NameInMap("Url")
        private String url;

        private SearchResult(Builder builder) {
            this.originalUrl = builder.originalUrl;
            this.searchEngine = builder.searchEngine;
            this.searchEngineUrl = builder.searchEngineUrl;
            this.snippet = builder.snippet;
            this.title = builder.title;
            this.url = builder.url;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SearchResult create() {
            return builder().build();
        }

        /**
         * @return originalUrl
         */
        public String getOriginalUrl() {
            return this.originalUrl;
        }

        /**
         * @return searchEngine
         */
        public String getSearchEngine() {
            return this.searchEngine;
        }

        /**
         * @return searchEngineUrl
         */
        public String getSearchEngineUrl() {
            return this.searchEngineUrl;
        }

        /**
         * @return snippet
         */
        public String getSnippet() {
            return this.snippet;
        }

        /**
         * @return title
         */
        public String getTitle() {
            return this.title;
        }

        /**
         * @return url
         */
        public String getUrl() {
            return this.url;
        }

        public static final class Builder {
            private String originalUrl; 
            private String searchEngine; 
            private String searchEngineUrl; 
            private String snippet; 
            private String title; 
            private String url; 

            private Builder() {
            } 

            private Builder(SearchResult model) {
                this.originalUrl = model.originalUrl;
                this.searchEngine = model.searchEngine;
                this.searchEngineUrl = model.searchEngineUrl;
                this.snippet = model.snippet;
                this.title = model.title;
                this.url = model.url;
            } 

            /**
             * <p>The original URL of the result on the search engine result page, which retains the address before redirection. This parameter is returned when IncludeOriginalUrl is set to true and the search engine provides the URL.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://www.baidu.com/link?url=example">https://www.baidu.com/link?url=example</a></p>
             */
            public Builder originalUrl(String originalUrl) {
                this.originalUrl = originalUrl;
                return this;
            }

            /**
             * <p>The search engine from which the result is retrieved.</p>
             * 
             * <strong>example:</strong>
             * <p>baidu</p>
             */
            public Builder searchEngine(String searchEngine) {
                this.searchEngine = searchEngine;
                return this;
            }

            /**
             * <p>The URL of the search engine result page that contains the result.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://www.baidu.com/s?wd=DTS">https://www.baidu.com/s?wd=DTS</a></p>
             */
            public Builder searchEngineUrl(String searchEngineUrl) {
                this.searchEngineUrl = searchEngineUrl;
                return this;
            }

            /**
             * <p>The summary of the web page content.</p>
             * 
             * <strong>example:</strong>
             * <p>Spring Boot makes it easy to create stand-alone, production-grade Spring based Applications.</p>
             */
            public Builder snippet(String snippet) {
                this.snippet = snippet;
                return this;
            }

            /**
             * <p>The title of the web page.</p>
             * 
             * <strong>example:</strong>
             * <p>Spring Boot</p>
             */
            public Builder title(String title) {
                this.title = title;
                return this;
            }

            /**
             * <p>The URL of the web page.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://xxx/projects/spring-boot">https://xxx/projects/spring-boot</a></p>
             */
            public Builder url(String url) {
                this.url = url;
                return this;
            }

            public SearchResult build() {
                return new SearchResult(this);
            } 

        } 

    }
}
